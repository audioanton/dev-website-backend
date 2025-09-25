package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.repositories.SubscriberRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class SubscriberServiceTest {
    @Autowired
    SubscriberService subscriberService;

    @Autowired
    SubscriberRepository subscriberRepository;

    String name, email, message;
    ContactForm unsubscribedForm;

    @BeforeEach
    public void setup(){
        this.name = "test";
        this.email = "test@example.com";
        this.message = "message";
        this.unsubscribedForm = ContactForm.builder().email(this.email).message(this.message).name(this.name).subscribed(false).build();
        this.subscriberRepository.deleteAll();
    }

    @Test
    void shouldNotSaveToDatabaseWhenOptedOut() {
        assertNull(subscriberRepository.findByEmailIgnoreCase(email));

        try {
            subscriberService.saveIfSubscribed(unsubscribedForm);
            assertNull(subscriberRepository.findByEmailIgnoreCase(email));

        } catch (Exception e) {
            fail("Unexpected exception: ", e);
        }
    }

    @Test
    void shouldSaveToDatabase() {
        assertNull(subscriberRepository.findByEmailIgnoreCase(email));

        try {
            unsubscribedForm.setSubscribed(true);
            subscriberService.saveIfSubscribed(unsubscribedForm);
            assertNotNull(subscriberRepository.findByEmailIgnoreCase(email));

        } catch (Exception e) {
            fail("Unexpected exception: ", e);
        }
    }

    @Test
    void shouldDoNothingWhenSavingExistingEmail() {
        assertNull(subscriberRepository.findByEmailIgnoreCase(email));

        try {
            unsubscribedForm.setSubscribed(true);
            subscriberService.saveIfSubscribed(unsubscribedForm);
            assertNotNull(subscriberRepository.findByEmailIgnoreCase(email));
            assertDoesNotThrow(() -> {
                subscriberService.saveIfSubscribed(unsubscribedForm);
            });
            assertNotNull(subscriberRepository.findByEmailIgnoreCase(email));

        } catch (Exception e) {
            fail("Unexpected exception: ", e);
        }


    }
}
