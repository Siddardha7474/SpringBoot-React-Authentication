package com.example.authentication.controller;

import com.example.authentication.dto.ForgotPasswordRequest;
import com.example.authentication.dto.LoginRequest;
import com.example.authentication.dto.OtpRequest;
import com.example.authentication.dto.RegisterRequest;
import com.example.authentication.dto.ResetOtpRequest;
import com.example.authentication.dto.ResetPasswordRequest;
import com.example.authentication.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/")
    public String home() {
        return "Spring Boot Authentication API is Running";
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/verify")
    public String verify(@RequestBody OtpRequest request) {
        return authService.verifyOtp(
                request.getEmail(),
                request.getOtp()
        );
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestBody ForgotPasswordRequest request) {
        return authService.forgotPassword(request);
    }

    @PostMapping("/verify-reset-otp")
    public String verifyResetOtp(@RequestBody ResetOtpRequest request) {
        return authService.verifyResetOtp(
                request.getEmail(),
                request.getOtp()
        );
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestBody ResetPasswordRequest request) {
        return authService.resetPassword(request);
    }
}