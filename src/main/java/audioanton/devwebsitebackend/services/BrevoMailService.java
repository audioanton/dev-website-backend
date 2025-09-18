package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.BrevoRequest;
import audioanton.devwebsitebackend.dtos.BrevoSuccessResponse;
import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import audioanton.devwebsitebackend.utils.MailAction;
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

    @Autowired
    private RestTemplate restTemplate;

    public boolean send(ContactForm contactForm, MailAction mailAction) throws InvalidAddressException {
        if (!isValidAddress(contactForm.getEmail()))
            throw new InvalidAddressException("Invalid Email address");

        return switch (mailAction) {
            case SEND -> sendMail(contactForm, false);
            case UNIT_TEST -> true;
            case INTEGRATION_TEST -> sendMail(contactForm, true);
        };
    }

    private boolean sendMail(ContactForm contactForm, boolean sandboxed) {
        HttpHeaders headers = getHttpHeaders();
        BrevoRequest request = getRequestBody();

        request.setHtmlContent(getHtmlContentFromContactForm(contactForm));
        if (sandboxed)
            request.setHeaders(Map.of("X-Sib-Sandbox", "drop"));

        HttpEntity<BrevoRequest> entity = new HttpEntity<>(request, headers);

        String apiUrl = "https://api.brevo.com/v3/smtp/email";
        ResponseEntity<BrevoSuccessResponse> response = restTemplate.postForEntity(apiUrl, entity, BrevoSuccessResponse.class);

        return response.getStatusCode().is2xxSuccessful();
    }

    private String getHtmlContentFromContactForm(ContactForm contactForm) {
        return String.format("""
                <html>
                    <ul>
                        <li>Sender: %s</li>
                        <li>Email: %s</li>
                        <li>Message: %s</li>
                    </ul>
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

    private BrevoRequest getRequestBody() {
        String senderEmail = "antonlarsson.musik@gmail.com";
        String senderName = "anton";
        String emailSubject = "New Contact Form Submission";

        return BrevoRequest.builder()
                .to(List.of(Map.of("name", senderName, "email", senderEmail)))
                .sender(Map.of("name", senderName, "email", senderEmail))
                .subject(emailSubject)
                .build();
    }
}
