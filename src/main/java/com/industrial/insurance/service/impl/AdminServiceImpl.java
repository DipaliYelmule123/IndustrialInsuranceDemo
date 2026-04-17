package com.industrial.insurance.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.industrial.insurance.dto.ApiResponse;
import com.industrial.insurance.entity.LoginAttempts;
import com.industrial.insurance.entity.User;
import com.industrial.insurance.repository.LoginAttemptRepository;
import com.industrial.insurance.repository.UserRepository;
import com.industrial.insurance.service.AdminService;
@Service
public class AdminServiceImpl implements AdminService{
	@Autowired
    private UserRepository userRepository;

    @Autowired
    private LoginAttemptRepository loginAttemptRepository;

    @Transactional
	@Override
	public ApiResponse unlockAccount(Long userId) {
		// TODO Auto-generated method stub
		User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

       
        user.setAccountLocked(0);

        
        LoginAttempts attempts = loginAttemptRepository.findByUser(user);

        if (attempts == null) {
            attempts = new LoginAttempts();
            attempts.setUser(user);
        }

        attempts.setAttemptCount(0);
        loginAttemptRepository.save(attempts);

        return new ApiResponse("SUCCESS", 
                "User account unlocked successfully");
    }

}
