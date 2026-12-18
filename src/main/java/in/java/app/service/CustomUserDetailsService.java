package in.java.app.service;

import in.java.app.entity.UserLogin;
import in.java.app.repository.UserLoginRepository;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserLoginRepository repo;

    public CustomUserDetailsService(UserLoginRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        UserLogin userLogin = repo.findByUsername(username);

        if (userLogin == null) {
            throw new UsernameNotFoundException("Username not found");
        }

        return new CustomUserDetails(userLogin);
    }
}