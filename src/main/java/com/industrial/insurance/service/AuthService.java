package com.industrial.insurance.service;
import com.industrial.insurance.dto.ApiResponse;

public interface AuthService {
	ApiResponse login(String username, String password);
    void processForgotPassword(String email);

}
