package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.models.Subscriber;
import audioanton.devwebsitebackend.repositories.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubscriberService {

    @Autowired
    SubscriberRepository subscriberRepository;

    public void saveIfSubscribed(ContactForm contactForm) {
        if (isSubscribedAndNotInDatabase(contactForm))
            subscriberRepository.save(
                    Subscriber.builder()
                            .email(contactForm.getEmail())
                            .build()
            );
    }

    private boolean isSubscribedAndNotInDatabase(ContactForm contactForm) {
        return contactForm.isSubscribed() && subscriberRepository.findByEmailIgnoreCase(contactForm.getEmail()) == null;
    }
}
