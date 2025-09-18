package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import audioanton.devwebsitebackend.utils.MailAction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MailServiceTest {

    @Autowired
    private BrevoMailService mailService;

    @Test
    void shouldSendWithValidAddress() {
        ContactForm validForm = ContactForm.builder()
                .name("name")
                .email("address@example.com")
                .message("message")
                .build();

        try {
            assertTrue(mailService.send(validForm, MailAction.UNIT_TEST));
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
            mailService.send(invalidForm, MailAction.UNIT_TEST);
        });
    }
}