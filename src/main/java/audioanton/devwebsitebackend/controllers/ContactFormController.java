package audioanton.devwebsitebackend.controllers;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import audioanton.devwebsitebackend.services.BrevoMailService;
import audioanton.devwebsitebackend.services.ContactFormSubmissionService;
import audioanton.devwebsitebackend.services.SubscriberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class ContactFormController {

    @Autowired
    private BrevoMailService mailService;

    @Autowired
    private ContactFormSubmissionService contactFormSubmissionService;

    @Autowired
    private SubscriberService subscriberService;

    public final static String SUCCESS_MESSAGE = "Successfully handled form";

    @PostMapping("/contact-form")
    public String handleForm(@RequestBody @Valid ContactForm contactForm) throws InvalidAddressException, IllegalAccessException {
        mailService.processAndSend(contactForm);
        contactFormSubmissionService.saveToDatabase(contactForm);
        subscriberService.saveIfSubscribed(contactForm);
        return SUCCESS_MESSAGE;
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, List<String>> handleException(MethodArgumentNotValidException e) {
        return Map.of("errors", e.getAllErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).toList());
    }
}
