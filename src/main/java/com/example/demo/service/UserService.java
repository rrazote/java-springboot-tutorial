package com.example.demo.service;

import com.example.demo.models.RequestUserDto;
import com.example.demo.models.UserDto;

import java.util.List;

public interface UserService {
	List<UserDto> findAllUsers();
	UserDto createUser(RequestUserDto newUser);
}
