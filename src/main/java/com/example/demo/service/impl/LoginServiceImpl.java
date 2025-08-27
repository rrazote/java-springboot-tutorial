package com.example.demo.service.impl;

import com.example.demo.models.RequestLoginDto;
import com.example.demo.models.ResponseLoginDto;
import com.example.demo.service.JwtService;
import com.example.demo.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {
	private final JwtService jwtService;

	private static final String HARDCODED_USERNAME = "admin";
	private static final String HARDCODED_PASSWORD = "admin";
	private static final List<String> HARDCODED_ROLES = List.of("ADMIN");

	@Override
	public ResponseLoginDto login(RequestLoginDto login) {
		if (!HARDCODED_USERNAME.equals(login.getUsername()) || !HARDCODED_PASSWORD.equals(login.getPassword())) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
		}

		String token = jwtService.generateToken(login.getUsername(), HARDCODED_ROLES);

		return ResponseLoginDto.builder().token(token).build();
	}
}
