package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Service.AuthService;
import com.lms.learning_management_system.dto.JwtResponse;
import com.lms.learning_management_system.dto.LoginRequest;
import com.lms.learning_management_system.dto.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request) {

        String token = authService.login(request);

        return new JwtResponse(token);
    }
}