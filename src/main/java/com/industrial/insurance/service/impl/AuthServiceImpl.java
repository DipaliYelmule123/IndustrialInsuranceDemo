package com.industrial.insurance.service.impl;

import com.industrial.insurance.dto.ApiResponse;
import com.industrial.insurance.entity.LoginAttempts;
import com.industrial.insurance.entity.PasswordResetToken;
import com.industrial.insurance.entity.User;
import com.industrial.insurance.repository.LoginAttemptRepository;
import com.industrial.insurance.repository.TokenRepository;
import com.industrial.insurance.repository.UserRepository;
import com.industrial.insurance.service.AuthService;
import com.industrial.insurance.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService{
//	 @Autowired
//	    private UserRepository userRepository;
	   @Autowired
	  private LoginAttemptRepository loginAttemptRepository;

    private final UserRepository userRepository;
    private final TokenRepository tokenRepository;
    private final EmailService emailService;

    public AuthServiceImpl(UserRepository userRepository,
                           TokenRepository tokenRepository,
                           EmailService emailService) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.emailService = emailService;
    }


    @Transactional
     @Override
	  public ApiResponse login(String username, String password) {
		User user = userRepository.findByUsername(username);

        if (user == null) {
            return new ApiResponse("ERROR", "User not found");
        }

        if (user.getAccountLocked() == 1) {
            return new ApiResponse("ERROR", "Account is locked. Contact admin.");
        }

        LoginAttempts attempts = loginAttemptRepository.findByUser(user);

        if (attempts == null) {
            attempts = new LoginAttempts();
            attempts.setUser(user);
            attempts.setAttemptCount(0);
        }

        if (user.getPassword().equals(password)) {

            attempts.setAttemptCount(0);
            loginAttemptRepository.save(attempts);

            return new ApiResponse("SUCCESS", "Login successful");
        }

        else {

            int count = attempts.getAttemptCount() + 1;
            attempts.setAttemptCount(count);

            if (count >= 3) {
                user.setAccountLocked(1);
                userRepository.save(user);
            }

            loginAttemptRepository.save(attempts);

            return new ApiResponse("ERROR", "Invalid credentials");
        }
    }

    @Override
    @Transactional
    public void processForgotPassword(String email) {
        userRepository.findByEmail(email).ifPresent(user -> {
            //System.out.println("DEBUG: Token saved for " + email + ". Now calling Email Service...");
            // 1. Clear any existing tokens for this user
            tokenRepository.deleteByEmail(email);

            // 2. Generate new token
            String token = UUID.randomUUID().toString();

            // 3. Save Token with Expiry
            PasswordResetToken resetToken = new PasswordResetToken();
            resetToken.setEmail(email);
            resetToken.setToken(token);
            resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
            tokenRepository.save(resetToken);

            // 4. Send Email
            emailService.sendResetEmail(email, token);
        });
    }

}
