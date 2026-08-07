package com.example.curdspring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.curdspring.dto.ApiResponse;
import com.example.curdspring.dto.LoginRequest;
import com.example.curdspring.dto.RegisterRequest;
import com.example.curdspring.service.EmployeeService;

@RestController
@CrossOrigin(originPatterns = "http://localhost:*")
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private EmployeeService employeeService;

	@PostMapping("/register")
	public ApiResponse register(@RequestBody RegisterRequest request) {
		return employeeService.register(request);
	}

	@PostMapping("/login")
	public ApiResponse login(@RequestBody LoginRequest request) {
		return employeeService.login(request);
	}

}
