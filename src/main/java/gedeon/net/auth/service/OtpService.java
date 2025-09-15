package gedeon.net.auth.service;

import gedeon.net.auth.entite.User;
import gedeon.net.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class OtpService {
    @Autowired
    private UserRepository userRepository;
    public String generateOtp(User user) {
        String otp = String.valueOf(new Random().nextInt(999999));
        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
        userRepository.save(user);
        return otp;
    }
    public boolean validateOtp(User user, String otp) {
        return user.getOtp() != null && user.getOtp().equals(otp)
                && user.getOtpExpiry().isAfter(LocalDateTime.now());
    }
}