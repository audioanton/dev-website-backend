package audioanton.devwebsitebackend.dtos;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class BrevoSender {
    private String name, email;
}
