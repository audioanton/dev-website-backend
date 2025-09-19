package audioanton.devwebsitebackend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BrevoRequestData {
    private String name, mail, subject;
}
