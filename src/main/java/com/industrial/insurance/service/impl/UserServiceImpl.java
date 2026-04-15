package com.industrial.insurance.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.industrial.insurance.dto.UserDto;
import com.industrial.insurance.entity.User;
import com.industrial.insurance.exception.ResourceNotFoundException;
import com.industrial.insurance.repository.UserRepository;
import com.industrial.insurance.service.UserService;
import com.industrial.insurance.util.AppConstant;
@Service
@Transactional
public class UserServiceImpl implements UserService{

	 @Autowired
	 private UserRepository repository;

	  @Override
	  public UserDto save(UserDto userDto) {

	   User user = new User();
	   user.setName(userDto.getName());
	   user.setEmail(userDto.getEmail());
	   user.setRole(userDto.getRole());
	   user.setUsername(userDto.getUsername());
	   user.setPassword(userDto.getPassword());

	   User savedUser = repository.save(user);

	     return new UserDto(
	        savedUser.getId(),
	        savedUser.getName(),
	        savedUser.getEmail(),
	        savedUser.getRole(),
	        savedUser.getUsername(),
	        savedUser.getPassword(),
	        savedUser.getAccountLocked()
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
	                user.getRole(),
	                user.getUsername(),
	                user.getPassword(),
	                user.getAccountLocked()
	        );
	    }

		@Override
		public int lockUser(String username) {
			 User user = repository.findByUsername(username);
			 if(user != null){
		            user.setAccountLocked(1);
		            repository.save(user);
		            return 1;
		        }
		        return 0;
		    }
	}