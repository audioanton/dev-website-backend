package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import audioanton.devwebsitebackend.utils.MailAction;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.regex.Pattern;

@Service
public class MailService {

    public boolean send(ContactForm contactForm, MailAction mailAction) throws InvalidAddressException {
        if (!isValidAddress(contactForm.getEmail()))
            throw new InvalidAddressException("Invalid Email address");

        return switch (mailAction) {
            case SEND -> sendMail(contactForm, false);
            case UNIT_TEST -> true;
            case INTEGRATION_TEST -> sendMail(contactForm, true);
            default -> false;
        };
    }

    private boolean sendMail(ContactForm contactForm, boolean sandboxed) {
        RestTemplate restTemplate = new RestTemplate();
        // HttpHeaders httpHeaders = new HttpHeaders();
        // restTemplate

        return false;
    }

    private boolean isValidAddress(@NotNull String email) {
        return Pattern.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$", email);
    }
}
