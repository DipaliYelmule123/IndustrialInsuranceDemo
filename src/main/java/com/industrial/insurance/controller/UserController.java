package com.industrial.insurance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
	System.out.println("Save API called");
	return userService.save(userDto);
}
@GetMapping("/{id}")
public UserDto getUserById(@PathVariable Long id) {
	System.out.println("Get API called with id: " + id);
    return userService.getUserById(id);
}
}
