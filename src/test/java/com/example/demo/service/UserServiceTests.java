package com.example.demo.service;

import com.example.demo.entities.UserEntity;
import com.example.demo.models.UserDto;
import com.example.demo.repositories.UserRepository;
import com.example.demo.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class UserServiceTests {
	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private UserServiceImpl userService;

	@Test
	void testGetAllUsers() {
		List<UserEntity> users = List.of(
			new UserEntity(1L, "Reymond"),
			new UserEntity(1L, "Marlyn")
		);

		Mockito.when(userRepository.findAll()).thenReturn(users);

		List<UserDto> result = userService.findAllUsers();

		Assertions.assertEquals(2, result.size());
	}
}
