package com.mybank.userservice.controller;

import com.mybank.userservice.entity.KycDocument;
import com.mybank.userservice.entity.User;
import com.mybank.userservice.service.KycService;
import com.mybank.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final KycService kycService;

    // ---------------- Registration ----------------
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, String> request) {
        try {
            User user = User.builder()
                    .username(request.get("username"))
                    .email(request.get("email"))
                    .passwordHash(request.get("password"))
                    .build();

            User createdUser = userService.registerUser(user);

            return ResponseEntity.ok(Map.of(
                    "userId", createdUser.getUserId(),
                    "message", "User registered successfully"
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // ---------------- Login ----------------
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> request) {
        try {
            String token = userService.loginUser(request.get("usernameOrEmail"), request.get("password"));
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "expiresIn", 86400 // 24 hours in seconds
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // ---------------- Profile ----------------
    @GetMapping("/profile/{userId}")
    public ResponseEntity<?> getProfile(@PathVariable Long userId) {
        try {
            User user = userService.getProfile(userId);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/profile/{userId}")
    public ResponseEntity<?> updateProfile(@PathVariable Long userId, @RequestBody Map<String, String> request) {
        try {
            User updatedUser = userService.updateProfile(userId, request.get("username"), request.get("email"));
            return ResponseEntity.ok(Map.of("message", "Profile updated successfully", "user", updatedUser));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // ---------------- KYC Submission ----------------
    @PostMapping("/kyc")
    public ResponseEntity<?> uploadKyc(@RequestParam Long userId,
                                       @RequestParam String documentType,
                                       @RequestParam MultipartFile file) {
        try {
            // For now, store only metadata; ignore actual file upload
            KycDocument kyc = KycDocument.builder()
                    .userId(userId)
                    .documentType(documentType)
                    .documentUrl("mock/path/" + file.getOriginalFilename())
                    .build();

            KycDocument savedKyc = kycService.uploadKyc(kyc);

            return ResponseEntity.ok(Map.of(
                    "kycId", savedKyc.getKycId(),
                    "status", savedKyc.getStatus()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // ---------------- Get all KYC documents ----------------
    @GetMapping("/kyc/{userId}")
    public ResponseEntity<?> getKycDocuments(@PathVariable Long userId) {
        try {
            List<KycDocument> kycDocs = kycService.getKycByUserId(userId);
            return ResponseEntity.ok(kycDocs);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
