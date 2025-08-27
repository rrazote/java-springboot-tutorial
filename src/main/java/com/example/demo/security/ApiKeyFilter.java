package com.example.demo.security;

import com.example.demo.config.ApiConfigProperties;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ApiKeyFilter extends OncePerRequestFilter {
	private final ApiConfigProperties apiConfigProperties;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
		throws ServletException, IOException {
		String path = request.getRequestURI();
		log.info("Incoming path: {}", path);
		if (path.equals("/api/users/login") ||
			path.startsWith("/swagger-ui") ||
			path.startsWith("/v3/api-docs") ||
			path.startsWith("/swagger-resources")) {
			filterChain.doFilter(request, response);
			return;
		}

		String authHeader = request.getHeader("Authorization");
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}

		String apiKey = request.getParameter("apiKey");
		if (apiConfigProperties.getKey() == null || !apiConfigProperties.getKey().equals(apiKey)) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			response.getWriter().write("Invalid api key.");
			return;
		}

		SecurityContextHolder.getContext().setAuthentication(
			new UsernamePasswordAuthenticationToken("apiKeyUser", null, List.of())
		);

		filterChain.doFilter(request, response);
	}
}
