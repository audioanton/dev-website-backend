package audioanton.devwebsitebackend;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.repositories.ContactFormSubmissionRepository;
import audioanton.devwebsitebackend.services.ContactFormSubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DevWebsiteBackendApplication {
    @Autowired
    ContactFormSubmissionService contactFormSubmissionService;
    @Autowired
    ContactFormSubmissionRepository contactFormSubmissionRepository;

    public static void main(String[] args) {

        SpringApplication.run(DevWebsiteBackendApplication.class, args);
    }

    //    Boostrap database with subscriber
    @Bean
    CommandLineRunner commandLineRunner() {
        return args -> {

            if (contactFormSubmissionRepository.findAll().isEmpty()) {
                contactFormSubmissionService.saveToDatabase(
                        ContactForm.builder()
                                .name("bingo")
                                .email("bootstrap@example.com")
                                .message("hello")
                                .subscribed(true)
                                .build()
                );
            }
        };
    }
}
