package com.portfolio.auth.service;

import com.portfolio.auth.model.UserCredential;
import com.portfolio.auth.repository.UserRepository;
import com.portfolio.auth.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    /**
     * Registers a new user in the system.
     * @param username The unique username
     * @param password The raw password
     * @return The saved UserCredential
     */
    public UserCredential register(String username, String password) {
        // Check if user exists logic could go here
        String encodedPassword = passwordEncoder.encode(password);
        UserCredential newUser = new UserCredential(username, encodedPassword, null);
        return userRepository.save(newUser);
    }

    /**
     * Authenticates a user and generates a JWT token.
     * @param username The username
     * @param password The raw password
     * @return A valid JWT token
     * @throws RuntimeException if authentication fails
     */
    public String generateToken(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .map(user -> jwtUtil.generateToken(username))
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }

    public void validateToken(String token) {
        jwtUtil.validateToken(token);
    }
}
