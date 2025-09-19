package audioanton.devwebsitebackend.controllers;

import audioanton.devwebsitebackend.dtos.ContactForm;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class MailControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void malformedContactFormShouldReturnErrorMessages() {
        ContactForm invalidEmail = ContactForm.builder().name("test").message("message").email("").build();
        ContactForm invalidName = ContactForm.builder().name("").message("message").email("test@example.com").build();
        var invalidMailResponse = this.restTemplate.postForObject("http://localhost:" + port + "/mail", invalidEmail, String.class);
        assertTrue(invalidMailResponse.contains("error"));
        assertTrue(invalidMailResponse.contains(ContactForm.EMPTY_EMAIL_MESSAGE));
        assertTrue(invalidMailResponse.contains(ContactForm.INVALID_EMAIL_MESSAGE));

        var invalidNameResponse = this.restTemplate.postForObject("http://localhost:" + port + "/mail", invalidName, String.class);
        assertTrue(invalidNameResponse.contains("error"));
        assertTrue(invalidNameResponse.contains(ContactForm.EMPTY_NAME_MESSAGE));
    }

}