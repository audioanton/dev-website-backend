package audioanton.devwebsitebackend.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;

@Entity
@Data
public class FormMessage {
    @Id
    @GeneratedValue
    private Long id;

    @CreatedDate
    private LocalDate created;

    private String message;
}
