package gedeon.net.auth.Controller;

import gedeon.net.auth.DTO.LoginRequest;
import gedeon.net.auth.DTO.OtpRequest;
import gedeon.net.auth.entite.User;
import gedeon.net.auth.repository.UserRepository;
import gedeon.net.auth.service.EmailService;
import gedeon.net.auth.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OtpService otpService;
    @Autowired
    private EmailService emailService;
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        Optional<User> userOpt = userRepository.findByUsername(request.getUsername());
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(request.getPassword())) {
            String otp = otpService.generateOtp(userOpt.get());
            emailService.sendOtpEmail(userOpt.get().getEmail(), otp);
            return ResponseEntity.ok("OTP envoyé à votre email.");
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }
    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody OtpRequest request) {
        Optional<User> userOpt = userRepository.findByUsername(request.getUsername());
        if (userOpt.isPresent() && otpService.validateOtp(userOpt.get(), request.getOtp())) {
            return ResponseEntity.ok("Authentification réussie");
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("OTP invalide ou expiré");
    }
}