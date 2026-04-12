package com.industrial.insurance.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.industrial.insurance.dto.UserDto;
import com.industrial.insurance.entity.User;
import com.industrial.insurance.repository.UserRepository;
import com.industrial.insurance.service.UserService;
@Service
public class UserServiceImpl implements UserService{

	@Autowired
    private UserRepository repository;
	@Override
	public UserDto save(UserDto userDto) {
		User user=new User();
		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setRole(userDto.getRole());
		
		User savedUser = repository.save(user);
		userDto.setId(savedUser.getId());
		return userDto;
	}

}
