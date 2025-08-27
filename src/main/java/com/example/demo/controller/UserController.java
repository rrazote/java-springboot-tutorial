package com.example.demo.controller;

import com.example.demo.controller.definitions.UserDocumentedController;
import com.example.demo.models.RequestLoginDto;
import com.example.demo.models.RequestUserDto;
import com.example.demo.models.ResponseLoginDto;
import com.example.demo.models.UserDto;
import com.example.demo.service.LoginService;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController implements UserDocumentedController {
	private final UserService userService;
	private final LoginService loginService;

	@Override
	public ResponseEntity<List<UserDto>> getAllUsers() {
		return ResponseEntity.ok(userService.findAllUsers());
	}

	@Override
	public ResponseEntity<UserDto> createUser(@RequestBody RequestUserDto newUser) {
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(newUser));
	}

	@Override
	public ResponseEntity<ResponseLoginDto> login(RequestLoginDto login) {
		return ResponseEntity.ok(loginService.login(login));
	}
}
