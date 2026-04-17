package com.industrial.insurance.service.impl;

import com.industrial.insurance.service.EmailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Value("${app.frontend.url}")
    private String resetdUrl;

    @Override
    @Async // Recommended: Don't make the user wait for the SMTP server
    public void sendResetEmail(String email, String token) {
        try{
            //System.out.println("DEBUG: Entering sendResetEmail method for: " + email);
            String resetUrl = resetdUrl + token;

            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setSubject("Password Reset Request");
            message.setText("To reset your password, click the link below:\n" + resetUrl +
                    "\n\nThis link will expire in 15 minutes.");

            mailSender.send(message);

        }catch(Exception e){
            System.err.println("Error sending email: " + e.getMessage());
            e.printStackTrace();
        }

    }
}