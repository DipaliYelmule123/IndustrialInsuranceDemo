package com.industrial.insurance.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.industrial.insurance.dto.ApiResponse;
import com.industrial.insurance.entity.LoginAttempts;
import com.industrial.insurance.entity.User;
import com.industrial.insurance.repository.LoginAttemptRepository;
import com.industrial.insurance.repository.UserRepository;
import com.industrial.insurance.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService{
	 @Autowired
	    private UserRepository userRepository;

	   @Autowired
	  private LoginAttemptRepository loginAttemptRepository;
	   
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

}
