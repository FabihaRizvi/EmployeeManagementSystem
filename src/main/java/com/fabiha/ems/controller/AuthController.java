package com.fabiha.ems.controller;

import com.fabiha.ems.dto.AuthRequest;
import com.fabiha.ems.model.RefreshToken;
import com.fabiha.ems.model.User;
import com.fabiha.ems.repository.UserRepository;
import com.fabiha.ems.security.JwtUtil;
import com.fabiha.ems.service.RefreshTokenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil,
                          RefreshTokenService refreshTokenService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody AuthRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email already registered"));
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("EMPLOYEE");
        user.setPermissions(Set.of(
                "CAN_VIEW_PROFILE",
                "CAN_REQUEST_LEAVE",
                "CAN_VIEW_OWN_ATTENDANCE"
        ));

        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "User registered successfully", "role", "EMPLOYEE"));
    }

    @PreAuthorize("hasAuthority('CAN_CREATE_EMPLOYEE')")
    @PostMapping("/admin/register")
    public ResponseEntity<?> adminRegister(@Valid @RequestBody AuthRequest request,
                                           @RequestParam String role) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email already registered"));
        }

        String normalizedRole = role.toUpperCase();
        if (!Set.of("ADMIN", "MANAGER", "EMPLOYEE").contains(normalizedRole)) {
            return ResponseEntity.badRequest().body(Map.of("message", "Invalid role. Must be ADMIN, MANAGER, or EMPLOYEE"));
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(normalizedRole);

        if ("ADMIN".equals(normalizedRole)) {
            user.setPermissions(Set.of(
                    "CAN_VIEW_EMPLOYEE", "CAN_CREATE_EMPLOYEE", "CAN_DELETE_EMPLOYEE",
                    "CAN_UPDATE_EMPLOYEE", "CAN_MANAGE_LEAVE",
                    "CAN_VIEW_ATTENDANCE", "CAN_ASSIGN_ASSETS"
            ));
        } else if ("MANAGER".equals(normalizedRole)) {
            user.setPermissions(Set.of(
                    "CAN_VIEW_EMPLOYEE", "CAN_APPROVE_LEAVE", "CAN_VIEW_ATTENDANCE",
                    "CAN_ASSIGN_ASSETS", "CAN_REQUEST_LEAVE"
            ));
        } else {
            user.setPermissions(Set.of(
                    "CAN_VIEW_PROFILE", "CAN_REQUEST_LEAVE", "CAN_VIEW_OWN_ATTENDANCE"
            ));
        }

        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "User registered successfully", "role", normalizedRole));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid email or password"));
        }

        String accessToken = jwtUtil.generateToken(user.getEmail(), user.getRole(), user.getPermissions());

        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

        return ResponseEntity.ok(Map.of(
                "accessToken", accessToken,
                "refreshToken", refreshToken.getToken(),
                "email", user.getEmail(),
                "role", user.getRole(),
                "permissions", user.getPermissions()
        ));
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestParam String refreshToken) {

        Optional<RefreshToken> tokenOpt = refreshTokenService.findByToken(refreshToken);

        if (tokenOpt.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid refresh token"));
        }

        RefreshToken verified;
        try {
            verified = refreshTokenService.verifyExpiry(tokenOpt.get());
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(Map.of("message", e.getMessage()));
        }

        User user = verified.getUser();

        RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(user);

        String newAccessToken = jwtUtil.generateToken(user.getEmail(), user.getRole(), user.getPermissions());

        return ResponseEntity.ok(Map.of(
                "accessToken", newAccessToken,
                "refreshToken", newRefreshToken.getToken()
        ));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestParam String refreshToken) {

        Optional<RefreshToken> tokenOpt = refreshTokenService.findByToken(refreshToken);

        if (tokenOpt.isPresent()) {
            refreshTokenService.deleteByUser(tokenOpt.get().getUser());
        }
        return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
    }
}
