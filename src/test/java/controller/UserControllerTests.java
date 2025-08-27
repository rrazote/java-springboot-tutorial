package controller;

import com.example.demo.TestCrudApplication;
import com.example.demo.security.ApiKeyFilter;
import com.example.demo.security.JwtAuthenticationFilter;
import com.example.demo.service.JwtService;
import com.example.demo.service.LoginService;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = TestCrudApplication.class)
@AutoConfigureMockMvc
class UserControllerTests {
	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ApiKeyFilter apiKeyFilter;

	@MockitoBean
	private JwtAuthenticationFilter jwtAuthenticationFilter;

	@MockitoBean
	private JwtService jwtService;

	@MockitoBean
	private UserService userService;

	@MockitoBean
	private LoginService loginService;

	@Test
	void getAllUsers() throws Exception {
		Mockito.when(userService.findAllUsers()).thenReturn(Collections.emptyList());

		mockMvc.perform(get("/api/users").contentType("application/json"))
			.andExpect(status().isOk());
	}
}
