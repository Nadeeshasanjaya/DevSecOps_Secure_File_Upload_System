package com.example.DevSecOps.service;


import com.example.DevSecOps.entity.User;
import com.example.DevSecOps.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class UserService {


    @Autowired
    private UserRepository userRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;



    public User registerUser(User user){


        user.setPassword(
                passwordEncoder.encode(
                        user.getPassword()
                )
        );


        user.setRole("USER");


        return userRepository.save(user);

    }





    public User loginUser(
            String email,
            String password){


        User user =
                userRepository
                .findByEmail(email)
                .orElseThrow(
                    () -> new RuntimeException(
                        "User not found"
                    )
                );



        if(passwordEncoder.matches(
                password,
                user.getPassword())){


            return user;


        }else{


            throw new RuntimeException(
                    "Invalid password"
            );

        }

    }





    public List<User> getAllUsers(){

        return userRepository.findAll();

    }


}