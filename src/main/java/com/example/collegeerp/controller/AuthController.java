package com.example.collegeerp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.collegeerp.entity.Role;
import com.example.collegeerp.entity.User;
import com.example.collegeerp.service.UserService;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("user", new User());

        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user,
                               Model model) {

        if (userService.existsByUsername(user.getUsername())) {

            model.addAttribute("error",
                    "Username already exists.");

            return "register";
        }

        if (userService.existsByEmail(user.getEmail())) {

            model.addAttribute("error",
                    "Email already exists.");

            return "register";
        }

        user.setRole(Role.STUDENT);

        userService.registerUser(user);

        model.addAttribute("success",
                "Registration successful. Please login.");

        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard() {

        return "dashboard";
    }

}