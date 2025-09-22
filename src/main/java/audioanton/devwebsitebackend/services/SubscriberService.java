package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.dtos.SubscriberDto;
import audioanton.devwebsitebackend.models.FormMessage;
import audioanton.devwebsitebackend.models.Subscriber;
import audioanton.devwebsitebackend.repositories.FormMessageRepository;
import audioanton.devwebsitebackend.repositories.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SubscriberService {
    @Autowired
    SubscriberRepository subscriberRepository;
    @Autowired
    FormMessageRepository formMessageRepository;

    public void deleteSubscriber(Long id) {
        subscriberRepository.deleteById(id);
    }

    public SubscriberDto getSubscriberDto(String email, String name) {
        return toSubscriberDto(subscriberRepository.findByEmailAndName(email, name));
    }

    public void saveSubcriber(ContactForm contactForm) throws IllegalAccessException {
        Subscriber subscriber;

        if (subscriberRepository.findByEmailAndName(contactForm.getEmail(), contactForm.getName()) != null) {
            subscriber = subscriberRepository.findByEmailAndName(contactForm.getEmail(), contactForm.getName());
            subscriber.getMessages().add(FormMessage.builder().message(contactForm.getMessage()).build());
        }
        else if (subscriberRepository.findByEmail(contactForm.getEmail()) != null) {
            throw new IllegalAccessException("Email or name incorrect");
        }
        else
            subscriber = Subscriber.builder()
                    .email(contactForm.getEmail())
                    .name(contactForm.getName())
                    .messages(getFormMessages(List.of(contactForm.getMessage())))
                    .build();

        subscriberRepository.save(subscriber);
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

    private FormMessage toFormMessage(String m) {
        return FormMessage.builder()
                .message(m)
                .build();
    }

    private List<String> toMessageStrings(List<FormMessage> messages) {
        return messages.stream().map(FormMessage::getMessage).toList();
    }

}
