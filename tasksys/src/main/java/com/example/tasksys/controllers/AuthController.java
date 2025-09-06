package com.example.tasksys.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.tasksys.auth.AuthResponse;
import com.example.tasksys.auth.JwtTokenService;
import com.example.tasksys.auth.LoginRequest;
import com.example.tasksys.dtos.CreateUserRequest;
import com.example.tasksys.entities.User;
import com.example.tasksys.services.UserService;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authManager;
    private final JwtTokenService jwt;

    public AuthController(UserService userService, AuthenticationManager authManager, JwtTokenService jwt) {
        this.userService = userService;
        this.authManager = authManager;
        this.jwt = jwt;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@RequestBody CreateUserRequest req) {
        User u = userService.createUser(req);
        // subject can be username (preferred) or email
        String subject = u.getUsername() != null ? u.getUsername() : u.getEmail();
        String token = jwt.generateToken(subject, Map.of("role", u.getRole().name()));
        return ResponseEntity.ok(new AuthResponse(token, "Bearer"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        String principal = auth.getName(); // username
        String token = jwt.generateToken(principal, Map.of(
                "role", auth.getAuthorities().iterator().next().getAuthority()));
        return ResponseEntity.ok(new AuthResponse(token, "Bearer"));
    }
}