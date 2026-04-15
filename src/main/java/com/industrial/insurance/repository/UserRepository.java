package com.industrial.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.industrial.insurance.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByUsername(String username);
}
