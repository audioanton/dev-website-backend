package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.dtos.SubscriberDto;
import audioanton.devwebsitebackend.models.FormMessage;
import audioanton.devwebsitebackend.models.Subscriber;
import audioanton.devwebsitebackend.repositories.SubscriberRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class SubscriberServiceTest {

    String name, email, message;
    ContactForm validForm;

    @BeforeEach
    public void setup(){
        this.name = "test";
        this.email = "test@example.com";
        this.message = "message";
        this.validForm = ContactForm.builder().email(this.email).message(this.message).name(this.name).subscribed(true).build();
        subscriberRepository.deleteAll();
    }

    @Autowired
    SubscriberService subscriberService;

    @Autowired
    SubscriberRepository subscriberRepository;

    @Test
    void shouldSaveValidSubscriber() {
        assertNull(subscriberRepository.findByEmail(email));

        try {
            subscriberService.saveIfSubscribed(validForm);

            Subscriber subscriber = subscriberRepository.findByEmail(email);

            assertNotNull(subscriber);
            assertEquals(name, subscriber.getName());
            assertEquals(email, subscriber.getEmail());
            assertEquals(message, subscriber.getMessages().stream().map(FormMessage::getMessage).toList().get(0));

        } catch (Exception e) {
            fail("Unexpected exception: ", e);
        }
    }

    @Test
    void shouldAddMessageToValidExistingEmailAndName() {
        try {
            subscriberService.saveIfSubscribed(validForm);
            Subscriber subscriber = subscriberRepository.findByEmail(email);
            assertEquals(message, subscriber.getMessages().stream().map(FormMessage::getMessage).toList().get(0));

            ContactForm newMessageForm = ContactForm.builder().name(name).email(email).message("new message").subscribed(true).build();
            subscriberService.saveIfSubscribed(newMessageForm);
            SubscriberDto updated = subscriberService.getSubscriberDto(email, name);
            assertTrue(updated.getMessages().contains(message));
            assertTrue(updated.getMessages().contains("new message"));

        } catch (Exception e) {
            fail("Unexpected exception: ", e);
        }
    }

    @Test
    void shouldNotSaveInvalidSubscriber() {
        assertNull(subscriberRepository.findByEmail(email));

        assertThrows(Exception.class, () -> {
            subscriberService.saveIfSubscribed(
                    ContactForm.builder()
                            .subscribed(true)
                            .build()
            );
        });

        assertThrows(IllegalAccessException.class, () -> {
            subscriberService.saveIfSubscribed(validForm);

            subscriberService.saveIfSubscribed(
                    ContactForm.builder()
                            .email(email)
                            .name("name")
                            .message("test")
                            .subscribed(true)
                            .build());
        });
    }

    @Test
    void shouldNotSaveWhenOptedOut() {
        assertFalse(subscriberRepository.existsSubscriberByEmailAndName(email, name));

        validForm.setSubscribed(false);
        try {
            subscriberService.saveIfSubscribed(validForm);
            assertFalse(subscriberRepository.existsSubscriberByEmailAndName(email, name));

        } catch (Exception e) {
            fail("Unexpected exception: ", e);
        }

    }


}