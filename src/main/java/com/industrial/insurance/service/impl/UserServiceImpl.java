package com.industrial.insurance.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.industrial.insurance.dto.UserDto;
import com.industrial.insurance.entity.User;
import com.industrial.insurance.exception.ResourceNotFoundException;
import com.industrial.insurance.repository.UserRepository;
import com.industrial.insurance.service.UserService;
import com.industrial.insurance.util.AppConstant;
@Service
public class UserServiceImpl implements UserService{

	 @Autowired
	 private UserRepository repository;

	  @Override
	  public UserDto save(UserDto userDto) {

	   User user = new User();
	   user.setName(userDto.getName());
	   user.setEmail(userDto.getEmail());
	   user.setRole(userDto.getRole());

	   User savedUser = repository.save(user);

	     return new UserDto(
	        savedUser.getId(),
	        savedUser.getName(),
	        savedUser.getEmail(),
	        savedUser.getRole()
	     );
	    }

	   	 @Override
	public UserDto getUserById(Long id) {
		 User user = repository.findById(id).orElse(null);

		 if (user == null) {
		     throw new ResourceNotFoundException(AppConstant.USER_NOT_FOUND);
		 }
	        return new UserDto(
	                user.getId(),
	                user.getName(),
	                user.getEmail(),
	                user.getRole()
	        );
	    }
	}