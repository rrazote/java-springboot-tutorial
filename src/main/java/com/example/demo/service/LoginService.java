package com.example.demo.service;

import com.example.demo.models.RequestLoginDto;
import com.example.demo.models.ResponseLoginDto;

public interface LoginService {
	public ResponseLoginDto login(RequestLoginDto login);
}
