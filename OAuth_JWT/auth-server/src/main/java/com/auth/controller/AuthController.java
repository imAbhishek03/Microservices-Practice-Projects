package com.auth.controller;

import com.auth.dto.LoginRequest;
import com.auth.dto.RefreshRequest;
import com.auth.dto.RegisterRequest;
import com.auth.entity.RefreshToken;
import com.auth.entity.User;
import com.auth.repo.RefreshTokenRepo;
import com.auth.repo.UserRepo;
import com.auth.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepo userRepo;
    private final RefreshTokenRepo refreshRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthController(UserRepo userRepo,
                          RefreshTokenRepo refreshRepo,
                          PasswordEncoder passwordEncoder,
                          AuthenticationManager authManager,
                          JwtService jwtService){
        this.userRepo = userRepo;
        this.refreshRepo = refreshRepo;
        this.passwordEncoder = passwordEncoder;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req){
        if (userRepo.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "username exists"));
        }
        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        // simple default role
        if(req.getRoles().isEmpty())
            u.setRoles(Set.of("ROLE_USER"));
        else
            u.setRoles(Set.of("ROLE_USER","ROLE_ADMIN"));
        userRepo.save(u);
        return ResponseEntity.ok(Map.of("status", "registered"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req){
        try {
            Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
            User u = userRepo.findByUsername(req.getUsername()).orElseThrow();
            String accessToken = jwtService.generateAccessToken(u.getUsername(), u.getRoles());
            String refreshTokenStr = jwtService.generateRefreshToken();

            RefreshToken refreshToken = new RefreshToken();
            refreshToken.setToken(refreshTokenStr);
            refreshToken.setUser(u);
            refreshToken.setExpiryDate(Instant.now().plusSeconds(jwtService.getRefreshTokenValiditySec()));
            refreshRepo.save(refreshToken);

            return ResponseEntity.ok(Map.of(
                    "accessToken", accessToken,
                    "refreshToken", refreshTokenStr,
                    "expiresIn", jwtService.getRefreshTokenValiditySec()
            ));
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(401).body(Map.of("error", "invalid credentials"));
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshRequest req){
        var maybe = refreshRepo.findByToken(req.getRefreshToken());
        if (maybe.isEmpty()) return ResponseEntity.status(401).body(Map.of("error", "invalid refresh token"));
        RefreshToken stored = maybe.get();
        if (stored.getExpiryDate().isBefore(Instant.now())){
            refreshRepo.delete(stored);
            return ResponseEntity.status(401).body(Map.of("error", "refresh token expired"));
        }
        User u = stored.getUser();
        String newAccess = jwtService.generateAccessToken(u.getUsername(), u.getRoles());
        return ResponseEntity.ok(Map.of("accessToken", newAccess));
    }

}

