package audioanton.devwebsitebackend.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ContactForm {
    @NotNull
    String email, name, message;
}
