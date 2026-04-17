package com.industrial.insurance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.industrial.insurance.dto.ApiResponse;
import com.industrial.insurance.dto.UnlockAccountRequest;
import com.industrial.insurance.service.AdminService;

@RestController
@RequestMapping("/api/v1/auth")
public class AdminController {
@Autowired
AdminService adminService;
@PostMapping("/unlock-account")
@PreAuthorize("hasRole('ADMIN')")
public ApiResponse unlockAccount(@RequestBody UnlockAccountRequest request) {
return	adminService.unlockAccount(request.getUserId());
}
}