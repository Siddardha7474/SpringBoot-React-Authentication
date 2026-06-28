package com.example.authentication.service;

import com.example.authentication.config.JwtService;
import com.example.authentication.dto.ForgotPasswordRequest;
import com.example.authentication.dto.LoginRequest;
import com.example.authentication.dto.RegisterRequest;
import com.example.authentication.dto.ResetPasswordRequest;
import com.example.authentication.entity.User;
import com.example.authentication.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public AuthService(UserRepository userRepository,
                       JwtService jwtService,
                       PasswordEncoder passwordEncoder,
                       EmailService emailService) {

        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    // ==========================
    // REGISTER
    // ==========================
    public String register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already exists";
        }

        String otp = String.format("%06d", new Random().nextInt(999999));

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");
        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
        user.setEnabled(false);
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        emailService.sendOtp(user.getEmail(), otp);

        return "Registration Successful.\nOTP has been sent to your email.";
    }

    // ==========================
    // VERIFY REGISTRATION OTP
    // ==========================
    public String verifyOtp(String email, String otp) {

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null)
            return "User not found";

        if (user.getOtp() == null)
            return "OTP not generated";

        if (!user.getOtp().equals(otp))
            return "Invalid OTP";

        if (user.getOtpExpiry().isBefore(LocalDateTime.now()))
            return "OTP Expired";

        user.setEnabled(true);
        user.setOtp(null);
        user.setOtpExpiry(null);

        userRepository.save(user);

        return "Account Verified Successfully";
    }

    // ==========================
    // LOGIN
    // ==========================
    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (user == null)
            return "Invalid Email";

        if (!user.isEnabled())
            return "Please verify your OTP first";

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword()))
            return "Invalid Password";

        return jwtService.generateToken(user.getEmail());
    }

    // ==========================
    // FORGOT PASSWORD
    // ==========================
    public String forgotPassword(ForgotPasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (user == null) {
            return "User not found";
        }

        String otp = String.format("%06d", new Random().nextInt(999999));

        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        userRepository.save(user);

        emailService.sendForgotPasswordOtp(user.getEmail(), otp);

        return "Password reset OTP has been sent to your email.";
    }

    // ==========================
    // VERIFY RESET OTP
    // ==========================
    public String verifyResetOtp(String email, String otp) {

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null)
            return "User not found";

        if (user.getOtp() == null)
            return "OTP not generated";

        if (!user.getOtp().equals(otp))
            return "Invalid OTP";

        if (user.getOtpExpiry().isBefore(LocalDateTime.now()))
            return "OTP Expired";

        return "OTP Verified Successfully";
    }

    // ==========================
    // RESET PASSWORD
    // ==========================
    public String resetPassword(ResetPasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (user == null)
            return "User not found";

        if (user.getOtp() == null)
            return "Please verify OTP first";

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));

        // Clear OTP after password reset
        user.setOtp(null);
        user.setOtpExpiry(null);

        userRepository.save(user);

        return "Password Reset Successfully";
    }
}