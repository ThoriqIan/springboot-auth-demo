package com.example.demo.auth;

import com.example.demo.user.User;
import com.example.demo.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public String register(String email, String password) {
        if (userRepository.findByEmail(email) != null) {
            return "Email already registered!";
        }
        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        userRepository.save(user);
        return "Registration successful!";
    }

    public String login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            return "Invalid email!";
        }
        if (!passwordEncoder.matches(password, user.getPassword())) {
            return "Invalid password!";
        }
        return "Login successful!";
    }
}
