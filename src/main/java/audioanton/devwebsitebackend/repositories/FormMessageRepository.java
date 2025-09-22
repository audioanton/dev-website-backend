package audioanton.devwebsitebackend.repositories;

import audioanton.devwebsitebackend.models.FormMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FormMessageRepository extends JpaRepository<FormMessage, Long> {
}
