package AlexandreS.user.repository;

import AlexandreS.user.model.userModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface userRepository extends JpaRepository<userModel, UUID> {
}
