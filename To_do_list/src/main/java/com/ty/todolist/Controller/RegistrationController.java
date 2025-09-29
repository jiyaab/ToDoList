package com.ty.todolist.Controller;

import com.ty.todolist.Entity.User;
import com.ty.todolist.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 1. Shows the registration form (signup.html)
    @GetMapping
    public String showRegistrationForm() {
        // This will try to resolve to src/main/resources/static/signup.html
        return "signup.html"; 
    }

    // 2. Processes the registration form submission
    @PostMapping
    public String processRegistration(@ModelAttribute User user) {
        // Check if username already exists
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            // In a real app, you would add an error message to the model
            return "redirect:/register?error=exists"; 
        }

        // HASH the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        // Redirect to login page after successful registration
        return "redirect:/login.html?registered=true";
    }
}