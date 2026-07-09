package com.example.DevSecOps.controller;


import com.example.DevSecOps.entity.User;
import com.example.DevSecOps.service.UserService;
import com.example.DevSecOps.service.AuditService;
import com.example.DevSecOps.security.JwtService;


import java.util.Map;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;




@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {


@Autowired
private AuditService auditService;

    @Autowired
    private UserService userService;


    @Autowired
    private JwtService jwtService;




    @PostMapping("/register")
    public User register(
            @RequestBody User user){


        return userService.registerUser(user);

    }




    @PostMapping("/login")
    public Map<String,String> login(
            @RequestBody User user){


        User loggedUser =
                userService.loginUser(
                        user.getEmail(),
                        user.getPassword()
                );



        String token =
        jwtService.generateToken(
                loggedUser.getEmail(),
                loggedUser.getRole()
        );


auditService.log(
        loggedUser.getEmail(),
        "LOGIN",
        "Successful login"
);


return Map.of(
        "token",
        token
);

    }





    @GetMapping("/users")
    public List<User> getUsers(){

        return userService.getAllUsers();

    }

}