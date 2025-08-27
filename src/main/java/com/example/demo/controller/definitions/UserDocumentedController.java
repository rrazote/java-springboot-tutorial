package com.example.demo.controller.definitions;

import com.example.demo.models.RequestLoginDto;
import com.example.demo.models.RequestUserDto;
import com.example.demo.models.ResponseLoginDto;
import com.example.demo.models.UserDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Tag(name = "User Controller", description = "Operations for user management.")
@ApiResponse(responseCode = "500", description = "Unexpected error occurred")
@ApiResponse(responseCode = "401", description = "Unauthorized")
@ApiResponse(responseCode = "403", description = "No Access")
@RequestMapping("/api/users")
@SecurityRequirement(name = "apiKey")
@SecurityRequirement(name = "bearerAuth")
public interface UserDocumentedController {
	@Operation(summary = "Get all users")
	@ApiResponse(responseCode = "200", description = "Successful retrieval of users",
		content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
			array = @ArraySchema(schema = @Schema(implementation = UserDto.class))))
	@GetMapping
	public ResponseEntity<List<UserDto>> getAllUsers();

	@ApiResponse(responseCode = "201", description = "Successful created new user",
		content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
			schema = @Schema(implementation = UserDto.class)))
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/new")
	public ResponseEntity<UserDto> createUser(@RequestBody RequestUserDto newUser);

	@ApiResponse(responseCode = "200", description = "Successfully authenticated",
		content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
			schema = @Schema(implementation = ResponseLoginDto.class))
	)
	@PostMapping("/login")
	public ResponseEntity<ResponseLoginDto> login(@RequestBody RequestLoginDto login);
}
