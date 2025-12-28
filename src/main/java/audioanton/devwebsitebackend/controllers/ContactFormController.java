package audioanton.devwebsitebackend.controllers;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.services.BrevoMailService;
import audioanton.devwebsitebackend.services.ContactFormSubmissionService;
import audioanton.devwebsitebackend.services.SubscriberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Map<String, String>> handleForm(@RequestBody @Valid ContactForm contactForm) {
        mailService.processAndSend(contactForm);
        contactFormSubmissionService.saveToDatabase(contactForm);
        subscriberService.saveIfSubscribed(contactForm);
        return ResponseEntity.ok(Map.of("message", SUCCESS_MESSAGE));
    }
}
