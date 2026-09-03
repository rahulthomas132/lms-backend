package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Role;
import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.Repository.RoleRepository;
import com.lms.learning_management_system.Repository.UserRepository;
import com.lms.learning_management_system.Security.JwtService;
import com.lms.learning_management_system.dto.JwtResponse;
import com.lms.learning_management_system.dto.LoginRequest;
import com.lms.learning_management_system.dto.RegisterRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;


    // =========================
    // REGISTER
    // =========================
    public String register(RegisterRequest request) {

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository
                .findByRoleName(request.getRole().toUpperCase())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User();

        user.setUsername(request.getUsername());
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);

        userRepository.save(user);

        return "User Registered Successfully";
    }


    // =========================
    // LOGIN
    // =========================
    public JwtResponse login(LoginRequest request) {

        // Step 1: Check username and password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // Step 2: Find user from database
        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        // Step 3: Generate JWT
        String token =
                jwtService.generateToken(user.getUsername());

        // Step 4: Get role
        String role = user.getRole().getRoleName();

        // Step 5: Return token + username + role
        return new JwtResponse(
                token,
                user.getUsername(),
                role
        );
    }
}