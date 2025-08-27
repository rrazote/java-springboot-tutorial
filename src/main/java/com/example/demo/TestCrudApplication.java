package com.example.demo;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
	info = @Info(
		title = "Test CRUD Application",
		description = "REST API Documentation"
	),
	servers = {
		@Server(url = "http://localhost:8080", description = "local server")
	}
)
@SecurityScheme(
	name = "apiKey",
	type = SecuritySchemeType.APIKEY,
	in = SecuritySchemeIn.QUERY,
	paramName = "apiKey"
)
@SecurityScheme(
	name = "bearerAuth",
	type = SecuritySchemeType.HTTP,
	scheme = "bearer",
	bearerFormat = "JWT"
)
public class TestCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestCrudApplication.class, args);
	}

}
