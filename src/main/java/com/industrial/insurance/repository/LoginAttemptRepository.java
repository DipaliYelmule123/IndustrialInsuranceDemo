package com.industrial.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.industrial.insurance.entity.LoginAttempts;
import com.industrial.insurance.entity.User;

public interface LoginAttemptRepository extends JpaRepository<LoginAttempts, Long>{
	LoginAttempts findByUser(User user);
}

