package audioanton.devwebsitebackend;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.repositories.SubscriberRepository;
import audioanton.devwebsitebackend.services.SubscriberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DevWebsiteBackendApplication {
    @Autowired
    SubscriberService subscriberService;
    @Autowired
    SubscriberRepository subscriberRepository;

    public static void main(String[] args) {

        SpringApplication.run(DevWebsiteBackendApplication.class, args);
    }

    //    Boostrap database with subscriber
    @Bean
    CommandLineRunner commandLineRunner() {
        return args -> {

            if (subscriberRepository.findAll().isEmpty()) {
                subscriberService.saveIfSubscribed(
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
