package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.BrevoRequestBody;
import audioanton.devwebsitebackend.dtos.ContactForm;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class BrevoMailServiceTest {

    @Autowired
    private BrevoMailService mailService;

    @Test
    void shouldGetExpectedRequestWithValidAddress() {
        ContactForm validForm = ContactForm.builder()
                .name("name")
                .email("address@example.com")
                .message("message")
                .build();

        BrevoRequestBody requestBody = mailService.getBrevoRequestBody(validForm);
        assertTrue(requestBody.getHtmlContent().contains("name"));
        assertTrue(requestBody.getHtmlContent().contains("address@example.com"));
        assertTrue(requestBody.getHtmlContent().contains("message"));
        assertEquals(validForm.getEmail(), requestBody.getReplyTo().get("email"));

    }
}