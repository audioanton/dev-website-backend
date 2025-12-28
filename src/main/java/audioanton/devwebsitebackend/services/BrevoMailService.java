package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.BrevoRequestBody;
import audioanton.devwebsitebackend.dtos.BrevoRequestData;
import audioanton.devwebsitebackend.dtos.BrevoResponse;
import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

@Service
public class BrevoMailService {
    @Value("${brevo.api-key}")
    String brevoApiKey;

    @Value(("${email.sender.address}"))
    String senderEmail;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${BREVO_DISABLED:false}")
    private boolean isDisabled;

    public BrevoRequestBody getBrevoRequestBody(ContactForm contactForm) throws InvalidAddressException {
        if (!isValidAddress(contactForm.getEmail()))
            throw new InvalidAddressException("Invalid Email address");

        BrevoRequestBody requestBody = getPopulatedRequestBody(getDefaultRequestData());

        if (contactForm.isSandboxed())
            requestBody.setSandboxed();

        requestBody.setHtmlContent(getHtmlContent(contactForm));
        requestBody.setReplyTo(Map.of("email", contactForm.getEmail()));
        return requestBody;
    }

    public ResponseEntity<BrevoResponse> sendBrevoRequest(BrevoRequestBody request) {
        HttpHeaders headers = getHttpHeaders();
        HttpEntity<BrevoRequestBody> entity = new HttpEntity<>(request, headers);

        String apiUrl = "https://api.brevo.com/v3/smtp/email";

        return restTemplate.postForEntity(apiUrl, entity, BrevoResponse.class);
    }

    private String getHtmlContent(ContactForm contactForm) {
        return String.format("""
                <html>
                    <h3>Contact Form Submission</h3>
                    <ul>
                        <li>Sender: %s</li>
                        <li>Email: %s</li>
                    </ul>
                    <h4>Message:</h4>
                    <p>
                        %s
                    </p>
                </html>
                """, contactForm.getName(), contactForm.getEmail(), contactForm.getMessage());
    }

    private boolean isValidAddress(@NotNull String email) {
        return Pattern.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$", email);
    }

    private HttpHeaders getHttpHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", "application/json");
        headers.add("api-key", brevoApiKey);
        headers.add("Content-Type", "application/json");
        return  headers;
    }

    private BrevoRequestData getDefaultRequestData() {
        return new BrevoRequestData("website-form", senderEmail, "New Contact For Submission");
    }

    private BrevoRequestBody getPopulatedRequestBody(BrevoRequestData requestData) {
        return BrevoRequestBody.builder()
                .to(List.of(Map.of("name", requestData.getName(), "email", requestData.getMail())))
                .sender(Map.of("name", requestData.getName(), "email", requestData.getMail()))
                .subject(requestData.getSubject())
                .build();
    }

    public void processAndSend(@Valid ContactForm contactForm) throws InvalidAddressException {
        if (this.isDisabled) {
            return;
        }

        sendBrevoRequest(getBrevoRequestBody(contactForm));
    }
}
