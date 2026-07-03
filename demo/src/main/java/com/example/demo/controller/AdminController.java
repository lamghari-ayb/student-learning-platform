package com.example.demo.controller;

import com.example.demo.entity.user;
import com.example.demo.entity.user;
import com.example.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepository;

    public AdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Valider un professeur
    @PutMapping("/approve-prof/{id}")
    public user approveProfessor(@PathVariable Long id) {

        user user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!"PROF".equals(user.getRole())) {
            throw new RuntimeException("This user is not a professor");
        }

        user.setApproved(true);
        return userRepository.save(user);
    }
}