package audioanton.devwebsitebackend.dtos;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class ContactFormSubmissionDto {
    private Long id;
    private String name, email;
    private String message;
    private LocalDate createdAt;

    @Override
    public String toString() {
        return "id: %d \nname: %s \nemail: %s \nsubscribed: %s \nmessages: \n%s".formatted(this.id, this.name, this.email, this
                .createdAt, this.message);
    }
}
