package com.mybank.userservice.service;

import com.mybank.userservice.entity.User;
import com.mybank.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // User registration
    public User registerUser(User user) throws Exception {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new Exception("Username already exists");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new Exception("Email already exists");
        }

        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        return userRepository.save(user);
    }

    // User login
    public String loginUser(String usernameOrEmail, String password) throws Exception {
        Optional<User> userOpt = userRepository.findByUsernameOrEmail(usernameOrEmail, usernameOrEmail);
        if (userOpt.isEmpty()) {
            throw new Exception("User not found");
        }

        User user = userOpt.get();
        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new Exception("Invalid password");
        }

        return jwtService.generateToken(user);
    }

    // Fetch profile
    public User getProfile(Long userId) throws Exception {
        return userRepository.findById(userId)
                .orElseThrow(() -> new Exception("User not found"));
    }

    // Update profile
    public User updateProfile(Long userId, String username, String email) throws Exception {
        User user = getProfile(userId);

        if (!user.getUsername().equals(username) && userRepository.existsByUsername(username)) {
            throw new Exception("Username already exists");
        }
        if (!user.getEmail().equals(email) && userRepository.existsByEmail(email)) {
            throw new Exception("Email already exists");
        }

        user.setUsername(username);
        user.setEmail(email);

        return userRepository.save(user);
    }
}
