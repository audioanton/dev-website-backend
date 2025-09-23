package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.models.ContactFormSubmission;
import audioanton.devwebsitebackend.repositories.ContactFormSubmissionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class ContactFormSubmissionServiceTest {

    String name, email, message;
    ContactForm validForm;

    @BeforeEach
    public void setup(){
        this.name = "test";
        this.email = "test@example.com";
        this.message = "message";
        this.validForm = ContactForm.builder().email(this.email).message(this.message).name(this.name).subscribed(true).build();
        contactFormSubmissionRepository.deleteAll();
    }

    @Autowired
    ContactFormSubmissionService contactFormSubmissionService;

    @Autowired
    ContactFormSubmissionRepository contactFormSubmissionRepository;

    @Test
    void shouldSaveToDatabaseValidContactForm() {
        assertEquals(List.of(), contactFormSubmissionRepository.findAllByEmail(email));

        try {
            contactFormSubmissionService.saveToDatabase(validForm);

            assertNotNull(contactFormSubmissionRepository.findAllByEmail(email));

            ContactFormSubmission contactFormSubmission = contactFormSubmissionRepository.findFirstByEmail(email);

            assertNotNull(contactFormSubmission);
            assertEquals(name, contactFormSubmission.getName());
            assertEquals(email, contactFormSubmission.getEmail());
            assertEquals(message, contactFormSubmission.getMessage());

        } catch (Exception e) {
            fail("Unexpected exception: ", e);
        }
    }

    @Test
    void shouldNotSaveToDatabaseInvalidContactForm() {
        assertEquals(List.of(), contactFormSubmissionRepository.findAllByEmail(email));

        assertThrows(Exception.class, () -> {
            contactFormSubmissionService.saveToDatabase(
                    ContactForm.builder()
                            .subscribed(true)
                            .build()
            );
        });
    }
}