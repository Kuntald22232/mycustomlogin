package in.java.app.repository;

import in.java.app.entity.UserLogin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserLoginRepository
        extends JpaRepository<UserLogin, Long> {

    UserLogin findByUsername(String username);

    boolean existsByUsername(String username);
}