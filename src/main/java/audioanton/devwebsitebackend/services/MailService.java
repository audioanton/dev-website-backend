package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.BrevoRequest;
import audioanton.devwebsitebackend.dtos.BrevoSender;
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
import java.util.regex.Pattern;

@Service
public class MailService {
    @Value("${brevo.api-key}")
    private String brevoApiKey;
    private final String senderEmail = "antonlarsson.musik@gmail.com";
    private final String senderName = "anton";
    private final String emailSubject = "New Contact Form Submission";
    private final String apiUrl = "https://api.brevo.com/v3/smtp/email";

    @Autowired
    private RestTemplate restTemplate;

    public boolean send(ContactForm contactForm, MailAction mailAction) throws InvalidAddressException {
        if (!isValidAddress(contactForm.getEmail()))
            throw new InvalidAddressException("Invalid Email address");

        return switch (mailAction) {
            case SEND -> sendMail(contactForm, false);
            case UNIT_TEST -> true;
            case INTEGRATION_TEST -> sendMail(contactForm, true);
            default -> false;
        };
    }

    private boolean sendMail(ContactForm contactForm, boolean sandboxed) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", "application/json");
        headers.add("api-key", brevoApiKey);
        headers.add("Content-Type", "application/json");

        BrevoRequest request = BrevoRequest.builder()
                .to(List.of(BrevoSender.builder()
                        .name(senderName)
                        .email(senderEmail)
                        .build()))
                .sender(
                        BrevoSender.builder()
                                .name(senderName)
                                .email(senderEmail)
                                .build()
                ).subject(emailSubject)
                .htmlContent(
                        String.format("%s %s %s", contactForm.getName(), contactForm.getEmail(), contactForm.getMessage())
                )
                .build();

        HttpEntity<BrevoRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<BrevoSuccessResponse> response = restTemplate.postForEntity(apiUrl, entity, BrevoSuccessResponse.class);
        return response.getStatusCode().is2xxSuccessful();
    }

    private boolean isValidAddress(@NotNull String email) {
        return Pattern.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$", email);
    }
}
