package in.java.app.controller;


import in.java.app.entity.UserLogin;
import in.java.app.service.UserLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MyController {

    @Autowired
    private UserLoginService service;

    @GetMapping("/")
    public String home()
    {
        return "<h1>After a Long time </h1>";
    }

    @PostMapping("/login")
    public UserLogin loginUser(@RequestBody UserLogin login)
    {
        return service.putUsername(login);
    }

}
