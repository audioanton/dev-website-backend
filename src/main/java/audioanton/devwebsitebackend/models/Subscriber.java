package audioanton.devwebsitebackend.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class Subscriber {
    @Id
    @GeneratedValue
    private Long id;

    @CreatedDate
    private LocalDate subscribed;

    @OneToMany
    private List<FormMessage> messages;

    @NotNull
    private String name;
    @NotNull
    @Email
    private String email;
}
