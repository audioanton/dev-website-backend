package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class MailService { //implements EmailService

    public boolean send(ContactForm contactForm, boolean isTest) throws InvalidAddressException {
        if (!isValidAddress(contactForm.getEmail()))
            throw new InvalidAddressException("Invalid Email address");
        if (isTest)
            return true;
        // sendMail(contactForm);
        return true;
    }

    private boolean isValidAddress(@NotNull String email) {
        return Pattern.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$", email);
    }
}
