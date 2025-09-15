package gedeon.net.auth.repository;

import gedeon.net.auth.entite.User;
import org.springframework.boot.autoconfigure.security.SecurityProperties;

import java.util.Optional;

public interface UserRepository extends JpaRepository<SecurityProperties.User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);

    void save(User user);
}