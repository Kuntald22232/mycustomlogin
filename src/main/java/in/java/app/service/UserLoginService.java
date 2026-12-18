
package in.java.app.service;

import in.java.app.dto.RegisterRequest;
import in.java.app.entity.UserLogin;
import in.java.app.repository.UserLoginRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserLoginService {

    private final UserLoginRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UserLoginService(
            UserLoginRepository repo,
            PasswordEncoder passwordEncoder) {

        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserLogin registerUser(RegisterRequest request) {

        if (repo.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException(
                    "Username already exists"
            );
        }

        UserLogin user = new UserLogin();

        user.setUsername(request.getUsername());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        return repo.save(user);
    }
}
