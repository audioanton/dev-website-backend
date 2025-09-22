package audioanton.devwebsitebackend;

import audioanton.devwebsitebackend.dtos.SubscriberDto;
import audioanton.devwebsitebackend.services.SubscriberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DevWebsiteBackendApplication {
    @Autowired
    SubscriberService subscriberService;

    public static void main(String[] args) {

        SpringApplication.run(DevWebsiteBackendApplication.class, args);
    }

    //    Boostrap database with users
    @Bean
    CommandLineRunner commandLineRunner() {
        return args -> {
            String email = "test@example.com";
            String name = "test";

            subscriberService.deleteSubscriber(152L);

            if (subscriberService.getSubscriber(email, name) == null) {
                subscriberService.saveSubcriber(
                        SubscriberDto.builder()
                                .email(email)
                                .name(name)
                                .messages(List.of("message"))
                                .build()
                );
            }
            System.out.println(subscriberService.getSubscriberDto(email, name));
        };
    }

}
