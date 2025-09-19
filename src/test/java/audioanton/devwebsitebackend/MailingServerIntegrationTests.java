package audioanton.devwebsitebackend;

import audioanton.devwebsitebackend.dtos.BrevoRequestBody;
import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import audioanton.devwebsitebackend.services.BrevoMailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.assertj.core.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class MailingServerIntegrationTests {
    @Autowired
    private BrevoMailService mailService;
    @Test
    void shouldSendMailSuccesfullyToBrevo() {
        try {
            ContactForm contactForm = ContactForm.builder()
                    .name("name")
                    .email("address@example.com")
                    .message("message")
                    .build();

            BrevoRequestBody request = mailService.getBrevoRequestBody(contactForm);
            request.setHeaders(Map.of("X-Sib-Sandbox", "drop"));

            var response = mailService.sendBrevoRequest(request);
            assertTrue(response.getStatusCode().is2xxSuccessful());

        } catch (InvalidAddressException e) {
            fail("Unexpected exception: %s", e.getMessage());
        }
    }
}
