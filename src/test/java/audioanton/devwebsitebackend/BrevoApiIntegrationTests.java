package audioanton.devwebsitebackend;

import audioanton.devwebsitebackend.dtos.BrevoRequestBody;
import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.services.BrevoMailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@TestPropertySource(locations = "src/test/resources/application-test.properties")
//@ActiveProfiles("test")
public class BrevoApiIntegrationTests {
    @Autowired
    private BrevoMailService mailService;

    // Requires ${BREVO_API_KEY)
    @Test
    void shouldSendMailSuccesfullyToBrevo() {
        try {
            ContactForm contactForm = ContactForm.builder()
                    .name("name")
                    .email("address@example.com")
                    .message("message")
                    .build();

            BrevoRequestBody request = mailService.getBrevoRequestBody(contactForm);
            request.setSandboxed();

            var response = mailService.sendBrevoRequest(request);
            assertTrue(response.getStatusCode().is2xxSuccessful());

        } catch (Exception e) {
            fail("Unexpected exception", e);
        }
    }
}
