package com.industrial.insurance.service;

public interface EmailService {
    void sendResetEmail(String email, String token);
}