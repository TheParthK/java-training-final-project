package com.example.OnlineFoodOrderingSystem.controller;

import com.example.OnlineFoodOrderingSystem.config.JwtUtil;
import com.example.OnlineFoodOrderingSystem.dto.AuthRequest;
import com.example.OnlineFoodOrderingSystem.dto.AuthResponse;
import com.example.OnlineFoodOrderingSystem.dto.RegisterRequest;
import com.example.OnlineFoodOrderingSystem.entity.User;
import com.example.OnlineFoodOrderingSystem.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authManager,
                          UserRepository userRepo,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.authManager = authManager;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

        // check if email already exists
        if (userRepo.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already in use!");
        }

        // create user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // hash password
        user.setName(request.getName());
        user.setPhone(request.getPhone());

        // assign role dynamically
        String role = "ROLE_" + request.getRole().toUpperCase(); // e.g., ROLE_CUSTOMER
        user.setRoles(Set.of(role));

        userRepo.save(user);

        return ResponseEntity.ok("User registered successfully with role: " + role);
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        User user = userRepo.findByEmail(request.getEmail()).get();
        String token = jwtUtil.generateToken(user.getEmail(), user.getRoles(), user.getId());
        String role = user.getRoles().iterator().next(); // pick first role
        return ResponseEntity.ok(new AuthResponse(token, role, user.getId()));

//        return ResponseEntity.ok(new AuthResponse(token));
    }
}
