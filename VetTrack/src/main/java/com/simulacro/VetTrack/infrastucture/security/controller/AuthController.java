package com.simulacro.VetTrack.infrastucture.security.controller;

import com.simulacro.VetTrack.infrastucture.exception.ResourceAlreadyExistsException;
import com.simulacro.VetTrack.infrastucture.security.model.UserEntity;
import com.simulacro.VetTrack.infrastucture.security.repository.UserRepository;
import com.simulacro.VetTrack.infrastucture.security.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    public String register(@RequestBody UserEntity user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new ResourceAlreadyExistsException("Username is already taken: " + user.getUsername());        }
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered!";
    }

    @PostMapping("/login")
    public String login(@RequestBody UserEntity user) {
        UserEntity u = userRepository.findByUsername(user.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!encoder.matches(user.getPassword(), u.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(u.getUsername());
    }
}
