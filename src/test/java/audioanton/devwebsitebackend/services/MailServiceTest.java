package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MailServiceTest {
    @Autowired
    private MailService mailService;

//    https://developers.brevo.com/docs/using-sandbox-mode-to-send-an-email
    @Test
    void shouldSendWithValidAddress() {
        ContactForm validForm = ContactForm.builder()
                .name("name")
                .email("address@example.com")
                .message("message")
                .build();

        try {
            assertTrue(mailService.send(validForm, true));
        } catch (InvalidAddressException e) {
            fail("unexpected exception");
        }
    }

    @Test
    void shouldNotSendWithInvalidAddress() {
        ContactForm invalidForm = ContactForm.builder()
                .name("name")
                .email("address-example.com")
                .message("message")
                .build();

        assertThrows(InvalidAddressException.class, () -> {
            mailService.send(invalidForm, true);
        });
    }
}