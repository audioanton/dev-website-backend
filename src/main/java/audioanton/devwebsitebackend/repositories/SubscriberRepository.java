package audioanton.devwebsitebackend.repositories;

import audioanton.devwebsitebackend.models.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {
    public Subscriber findByEmail(String email);
    public Subscriber findByEmailAndName(String email, String name);

    public boolean existsSubscriberByEmail(String email);

    public boolean existsSubscriberByEmailAndName(String email, String name);
}
