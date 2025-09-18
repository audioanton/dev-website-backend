package audioanton.devwebsitebackend.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContactForm {
    @NotNull
    String name, email, message;
}
