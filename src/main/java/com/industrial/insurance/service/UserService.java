package com.industrial.insurance.service;

import com.industrial.insurance.dto.UserDto;

public interface UserService {
UserDto save(UserDto userDto);
UserDto getUserById(Long id);
int lockUser(String username);
}
