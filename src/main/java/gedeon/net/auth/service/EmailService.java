package gedeon.net.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.*;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;
    public void sendOtpEmail(String to, String otp) {SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(to);
        msg.setSubject("Votre code OTP");
        msg.setText("Votre code OTP est : " + otp);
        mailSender.send(msg);
    }
}