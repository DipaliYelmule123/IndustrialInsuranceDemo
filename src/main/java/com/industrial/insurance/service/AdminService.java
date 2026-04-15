package com.industrial.insurance.service;

import com.industrial.insurance.dto.ApiResponse;

public interface AdminService {
    ApiResponse unlockAccount(Long userId);
}
