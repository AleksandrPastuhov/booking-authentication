package authentication.domain;

import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByLogin(String login);

    @EntityGraph(attributePaths = "roles")
    Optional<User> findByLogin(String login);

    Optional<User> findByUsername(String username);
}
