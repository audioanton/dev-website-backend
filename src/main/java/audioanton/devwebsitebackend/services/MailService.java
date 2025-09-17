package audioanton.devwebsitebackend.services;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    public boolean send(ContactForm contactForm, boolean isTest) throws InvalidAddressException {
        if (!isValidAddress(contactForm.getEmail()))
            throw new InvalidAddressException("Invalid Email address");
        return true;
    }

    private boolean isValidAddress(@NotNull String email) {
        return false;
    }
}
