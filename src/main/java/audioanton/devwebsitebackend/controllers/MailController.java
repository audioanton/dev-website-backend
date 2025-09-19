package audioanton.devwebsitebackend.controllers;

import audioanton.devwebsitebackend.dtos.ContactForm;
import audioanton.devwebsitebackend.exceptions.InvalidAddressException;
import audioanton.devwebsitebackend.services.BrevoMailService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class MailController {

    @Autowired
    private BrevoMailService mailService;

    @PostMapping("/mail")
    public String postEmail(@RequestBody @Valid ContactForm contactForm) throws InvalidAddressException {
        mailService.processAndSend(contactForm);
        return "Success";
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, List<String>> handleException(MethodArgumentNotValidException e) {
        return Map.of("errors", e.getAllErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).toList());
    }
}
