package audioanton.devwebsitebackend.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
@Builder
public class ContactForm {
    @NotNull
    String name, email, message;


}
