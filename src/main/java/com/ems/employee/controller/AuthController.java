package com.ems.employee.controller;

import com.ems.employee.RegisterRequest;

import com.ems.employee.entity.User;

import com.ems.employee.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController

@RequestMapping("/api/auth")

public class AuthController {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder){


        this.userRepository = userRepository;

        this.passwordEncoder = passwordEncoder;


    }


@PostMapping ("/register")

public Map<String,String> registerUser(@RequestBody RegisterRequest request){

if(userRepository.findByUsername(request.getUsername()).isPresent()){


    throw new IllegalArgumentException("Username already exists");


}


User user = new User();

user.setUsername(request.getUsername());

user.setPassword(passwordEncoder.encode(request.getPassword()));

user.setRole("USER");

userRepository.save(user);

return Map.of("message","User registered successfully");


}

    
}
