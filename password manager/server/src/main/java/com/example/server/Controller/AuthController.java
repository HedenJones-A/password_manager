package com.example.server.Controller;

// import com.example.server.dto.AuthRequest;
// import com.example.server.dto.RegisterRequest;
import com.example.server.Model.User;
import com.example.server.Repository.UserRepository;
import com.example.server.dto.AuthRequest;
import com.example.server.dto.RegisterRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;

    public AuthController(UserRepository userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    // Register a new user (default role = USER unless specified)
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest req) {
        if (userRepo.existsByUsername(req.getUsername())) {
            return ResponseEntity.badRequest().body("Username already taken");
        }

        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(encoder.encode(req.getPassword()));
        u.setRole(req.getRole()); // can be USER or ADMIN
        userRepo.save(u);

        return ResponseEntity.ok("User registered with role: " + u.getRole());
    }

    // Login (returns role only, no JWT)
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequest req) {
        User u = userRepo.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(req.getPassword(), u.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid credentials");
        }

        return ResponseEntity.ok(u.getRole().name());
    }
}
