package com.industrial.insurance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.industrial.insurance.dto.UserDto;
import com.industrial.insurance.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

@Autowired
private UserService userService;
@PostMapping
public UserDto save(@RequestBody UserDto userDto) {
	return userService.save(userDto);
}
}
