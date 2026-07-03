package com.example.demo.controller;

import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.LoginRequest;
import com.example.demo.entity.user;
import com.example.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public user register(@RequestBody RegisterRequest request) {

        user user = new user();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        if ("PROF".equals(request.getRole())) {
            user.setApproved(false);
        } else {
            user.setApproved(true);
        }

        return userRepository.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        user user = userRepository.findByEmail(request.getEmail());

        if (user == null) {
            return "Email not found";
        }

        if (!user.getPassword().equals(request.getPassword())) {
            return "Wrong password";
        }

        if ("PROF".equals(user.getRole()) && !user.getApproved()) {
            return "Professor not approved yet";
        }

        return "Login successful";
    }
}