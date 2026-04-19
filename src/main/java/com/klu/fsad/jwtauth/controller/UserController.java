package com.klu.fsad.jwtauth.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @GetMapping("/admin/add")
    public String add() {
        return "Admin: Added Employee";
    }

    @GetMapping("/admin/delete")
    public String delete() {
        return "Admin: Deleted Employee";
    }

    @GetMapping("/employee/profile")
    public String profile() {
        return "Employee Profile Data";
    }
}