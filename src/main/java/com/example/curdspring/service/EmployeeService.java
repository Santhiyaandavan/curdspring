package com.example.curdspring.service;

import com.example.curdspring.dto.ApiResponse;
import com.example.curdspring.dto.LoginRequest;
import com.example.curdspring.dto.RegisterRequest;

public interface EmployeeService {

	ApiResponse register(RegisterRequest request);

	ApiResponse login(LoginRequest request);

}
