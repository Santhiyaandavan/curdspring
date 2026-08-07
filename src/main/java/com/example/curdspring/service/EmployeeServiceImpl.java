package com.example.curdspring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.curdspring.dto.ApiResponse;
import com.example.curdspring.dto.LoginRequest;
import com.example.curdspring.dto.RegisterRequest;
import com.example.curdspring.entity.Employee;
import com.example.curdspring.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public ApiResponse register(RegisterRequest request) {
		if (employeeRepository.existsByUsername(request.getUsername())) {
			return new ApiResponse(false, "Username already exists");
		}
		if (employeeRepository.existsByEmail(request.getEmail())) {
			return new ApiResponse(false, "Email already exists");
		}

		Employee employee = new Employee();
		employee.setFullName(request.getFullName());
		employee.setEmail(request.getEmail());
		employee.setMobileNumber(request.getMobileNumber());
		employee.setUsername(request.getUsername());
		employee.setPassword(request.getPassword());
		employee.setDepartment(request.getDepartment());
		employee.setDesignation(request.getDesignation());
		employee.setStatus("Active");

		employeeRepository.save(employee);
		return new ApiResponse(true, "Registration Successful");
	}

	@Override
	public ApiResponse login(LoginRequest request) {
		Employee employee = employeeRepository.findByUsernameAndPassword(request.getUsername(), request.getPassword());
		if (employee != null) {
			return new ApiResponse(true, "Login Successful");
		}
		return new ApiResponse(false, "Invalid Username or Password");
	}

}
