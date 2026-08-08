package com.example.curdspring.service;

import java.util.List;

import com.example.curdspring.dto.ApiResponse;
import com.example.curdspring.dto.EmployeeDto;
import com.example.curdspring.dto.UpdateEmployeeRequest;

public interface EmployeeManagementService {

	List<EmployeeDto> getAllEmployees();

	EmployeeDto getEmployeeById(Long id);

	ApiResponse updateEmployee(Long id, UpdateEmployeeRequest request);

	ApiResponse deleteEmployee(Long id);

	List<EmployeeDto> searchEmployees(String keyword);

	List<EmployeeDto> getEmployeesByDepartment(String department);

}
