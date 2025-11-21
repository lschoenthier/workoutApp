package com.ludwig.gym_tracker.controller;

import com.ludwig.gym_tracker.dto.CommonDtos.*;
import com.ludwig.gym_tracker.dto.AuthDtos.*;
import com.ludwig.gym_tracker.model.User;
import com.ludwig.gym_tracker.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    public ResponseEntity<IdResponse> register(@Valid @RequestBody RegisterRequest req) {
        int id = authService.createUser(req.username(), req.password());
        return ResponseEntity.created(URI.create("/api/auth/users/" + id))
                .body(new IdResponse(id));
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req) {
        boolean ok = authService.login(req.username(), req.password());
        return ok ? ResponseEntity.ok(new LoginResponse(true))
                : ResponseEntity.status(401).body(new LoginResponse(false));
    }

    @GetMapping("/me")
    public MeResponse me(@RequestParam int userId) {
        User u = authService.getUserById(userId);
        return new MeResponse(u.getUserId(), u.getUsername());
    }
}