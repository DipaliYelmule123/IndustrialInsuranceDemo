package com.industrial.insurance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

@PostMapping("/lock")
public ResponseEntity<String> lockUser(@RequestParam String username) {
    int result = userService.lockUser(username);
    if(result == 1){
        return ResponseEntity.ok("User locked successfully");
    }
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
}
}
