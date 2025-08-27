package com.example.demo.service.impl;

import com.example.demo.entities.UserEntity;
import com.example.demo.models.RequestUserDto;
import com.example.demo.models.UserDto;
import com.example.demo.repositories.UserRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	@Override
	public List<UserDto> findAllUsers() {
		List<UserEntity> userEntities = userRepository.findAll();
		List<UserDto> userDtos = new ArrayList<>();

		if (!userEntities.isEmpty()) {
			userDtos = userEntities.stream().map(entity -> UserDto.builder().id(entity.getId()).name(entity.getName()).build()).toList();
		}

		return userDtos;
	}

	@Override
	public UserDto createUser(RequestUserDto newUser) {
		UserEntity newUserEntity = userRepository.save(UserEntity.builder().name(newUser.getName()).build());
		return UserDto.builder()
			.id(newUserEntity.getId())
			.name(newUserEntity.getName())
			.build();
	}
}
