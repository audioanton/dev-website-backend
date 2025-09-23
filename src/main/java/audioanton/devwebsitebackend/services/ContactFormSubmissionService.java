package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.dtos.ContactFormSubmissionDto;
import audioanton.devwebsitebackend.models.FormMessage;
import audioanton.devwebsitebackend.models.ContactFormSubmission;
import audioanton.devwebsitebackend.repositories.FormMessageRepository;
import audioanton.devwebsitebackend.repositories.ContactFormSubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactFormSubmissionService {
    @Autowired
    ContactFormSubmissionRepository contactFormSubmissionRepository;

    public void saveToDatabase(ContactForm contactForm) throws IllegalAccessException {
        contactFormSubmissionRepository.save(createNewSubscriber(contactForm));
    }

    private ContactFormSubmission createNewSubscriber(ContactForm contactForm) {
        return ContactFormSubmission.builder()
                .email(contactForm.getEmail())
                .name(contactForm.getName())
                .message(contactForm.getMessage())
                .build();
    }

}
