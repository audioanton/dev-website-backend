package audioanton.devwebsitebackend.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
@Builder
public class ContactForm {
    public static final String INVALID_NAME_LENGTH_MESSAGE = "Invalid name length",
            EMPTY_NAME_MESSAGE = "Name is required",
            INVALID_EMAIL_MESSAGE = "Invalid email",
            INVALID_EMAIL_LENGTH_MESSAGE = "Invalid email length",
            EMPTY_EMAIL_MESSAGE = "Email is required",
            EMPTY_MESSAGE_MESSAGE = "Message can't be empty",
            INVALID_MESSAGE_LENGTH_MESSAGE = "Invalid message length";

    @NotEmpty(message = ContactForm.EMPTY_NAME_MESSAGE) @Length(max = 25, message = ContactForm.INVALID_NAME_LENGTH_MESSAGE)
    private String name;

    @NotEmpty(message = ContactForm.EMPTY_EMAIL_MESSAGE) @Length(max = 200, message = ContactForm.INVALID_EMAIL_LENGTH_MESSAGE) @Email(message = ContactForm.INVALID_EMAIL_MESSAGE, regexp = "^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$")
    private String email;

    @NotEmpty(message = ContactForm.EMPTY_MESSAGE_MESSAGE) @Length(max = 200, message = ContactForm.INVALID_MESSAGE_LENGTH_MESSAGE)
    private String message;

    @Builder.Default
    private boolean sandboxed = false;

    @Builder.Default
    private boolean subscribed = false;
}
