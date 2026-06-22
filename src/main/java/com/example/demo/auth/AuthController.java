package com.example.demo.auth;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(value = "/register", consumes = "application/x-www-form-urlencoded")
    public String register(@RequestParam String email, @RequestParam String password) {
        return authService.register(email, password);
    }

    @PostMapping(value = "/login", consumes = "application/x-www-form-urlencoded")
    public String login(@RequestParam String email, @RequestParam String password) {
        return authService.login(email, password);
    }
}

