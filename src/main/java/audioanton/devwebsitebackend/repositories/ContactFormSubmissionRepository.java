package audioanton.devwebsitebackend.repositories;

import audioanton.devwebsitebackend.models.ContactFormSubmission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactFormSubmissionRepository extends JpaRepository<ContactFormSubmission, Integer> {
    public List<ContactFormSubmission> findAllByEmail(String email);
    public ContactFormSubmission findFirstByEmail(String email);
}
