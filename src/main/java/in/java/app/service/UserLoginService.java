package in.java.app.service;

import in.java.app.entity.UserLogin;
import in.java.app.repository.UserLoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserLoginService {

    @Autowired
    private UserLoginRepository repo;


    public UserLogin putUsername(UserLogin login)
    {
        return repo.save(login);
    }

    public List<UserLogin> showUserDetails()
    {
        return repo.findAll();
    }
}
