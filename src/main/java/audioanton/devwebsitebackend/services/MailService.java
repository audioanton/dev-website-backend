package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import audioanton.devwebsitebackend.utils.MailAction;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class MailService { //implements EmailService

    public boolean send(ContactForm contactForm, MailAction mailAction) throws InvalidAddressException {
        if (!isValidAddress(contactForm.getEmail()))
            throw new InvalidAddressException("Invalid Email address");

        return switch (mailAction) {
            case SEND -> false; //sendMail(contactForm);
            case UNIT_TEST -> true;
            case INTEGRATION_TEST -> false;
            default -> false;
        };
    }

    private boolean isValidAddress(@NotNull String email) {
        return Pattern.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$", email);
    }
}
