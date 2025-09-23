package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.dtos.SubscriberDto;
import audioanton.devwebsitebackend.models.FormMessage;
import audioanton.devwebsitebackend.models.Subscriber;
import audioanton.devwebsitebackend.repositories.FormMessageRepository;
import audioanton.devwebsitebackend.repositories.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriberService {
    @Autowired
    SubscriberRepository subscriberRepository;
    @Autowired
    FormMessageRepository formMessageRepository;

    public SubscriberDto getSubscriberDto(String email, String name) {
        return toSubscriberDto(subscriberRepository.findByEmailAndName(email, name));
    }

    public void saveIfSubscribed(ContactForm contactForm) throws IllegalAccessException {
        Subscriber subscriber;

        if (!contactForm.isSubscribed())
            return;

        else if (subscriberRepository.existsSubscriberByEmailAndName(contactForm.getEmail(), contactForm.getName()))
            subscriber = updateSubscriber(contactForm);

        else if (subscriberRepository.existsSubscriberByEmail(contactForm.getEmail()))
            throw new IllegalAccessException("Email or name incorrect");

        else
            subscriber = createNewSubscriber(contactForm);

        subscriberRepository.save(subscriber);
    }

    private Subscriber updateSubscriber(ContactForm contactForm) {
        Subscriber subscriber = subscriberRepository.findByEmailAndName(contactForm.getEmail(), contactForm.getName());
        subscriber.getMessages().add(formMessageRepository.save(FormMessage.builder().message(contactForm.getMessage()).build()));
        return subscriber;
    }

    private Subscriber createNewSubscriber(ContactForm contactForm) {
        return Subscriber.builder()
                .email(contactForm.getEmail())
                .name(contactForm.getName())
                .messages(getFormMessages(List.of(contactForm.getMessage())))
                .build();
    }

    private SubscriberDto toSubscriberDto(Subscriber subscriber) {
        return SubscriberDto.builder()
                .id(subscriber.getId())
                .name(subscriber.getName())
                .email(subscriber.getEmail())
                .messages(toMessageStrings(subscriber.getMessages()))
                .createdAt(subscriber.getCreatedAt())
                .build();
    }

    private List<FormMessage> getFormMessages(List<String> stringMessages) {
        return formMessageRepository.saveAll(
                stringMessages.stream().map(this::toFormMessage).toList()
        );
    }

    private FormMessage toFormMessage(String message) {
        return FormMessage.builder()
                .message(message)
                .build();
    }

    private List<String> toMessageStrings(List<FormMessage> messages) {
        return messages.stream().map(FormMessage::getMessage).toList();
    }

}
