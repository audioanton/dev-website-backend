package audioanton.devwebsitebackend;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import audioanton.devwebsitebackend.services.BrevoMailService;
import audioanton.devwebsitebackend.utils.MailAction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class MailingServerIntegrationTests {
    @Autowired
    private BrevoMailService mailService;
    //    https://developers.brevo.com/docs/using-sandbox-mode-to-send-an-email
    @Test
    void shouldSendMailSuccesfullyToBrevo() {
        try {
            var reply = mailService.send(
                    ContactForm.builder()
                            .email("address@example.com")
                            .name("name")
                            .message("message")
                            .build(),
                    MailAction.INTEGRATION_TEST
            );
            assertTrue(reply);
        } catch (InvalidAddressException e) {
            fail("Unexpected exception");
        }
    }
}
