package com.kaif.notes.service.Impl;

import com.kaif.notes.core.errors.exceptions.BadResquestException;
import com.kaif.notes.core.errors.exceptions.ResourceNotFoundException;
import com.kaif.notes.core.security.JwtUtil;
import com.kaif.notes.entity.User;
import com.kaif.notes.repository.UserRepository;
import com.kaif.notes.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public String register(User user) {

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new BadResquestException("Email already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return "User Registered Successfully";
    }

    @Override
    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BadResquestException("Invalid credentials");
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}
