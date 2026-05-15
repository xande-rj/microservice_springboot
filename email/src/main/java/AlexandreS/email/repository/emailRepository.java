package AlexandreS.email.repository;

import AlexandreS.email.model.emailModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface emailRepository extends JpaRepository<emailModel, UUID> {
}
