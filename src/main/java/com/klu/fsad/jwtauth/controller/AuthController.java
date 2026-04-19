package com.klu.fsad.jwtauth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klu.fsad.jwtauth.repository.UserRepository;
import com.klu.fsad.jwtauth.security.JwtUtil;
import com.klu.fsad.jwtauth.entity.User;
@RestController
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = repo.findByUsername(user.getUsername());

        if (dbUser == null) {
            return "User not found";
        }

        if (!dbUser.getPassword().equals(user.getPassword())) {
            return "Invalid password";
        }

        return jwtUtil.generateToken(user.getUsername());
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return repo.save(user);
    }
}