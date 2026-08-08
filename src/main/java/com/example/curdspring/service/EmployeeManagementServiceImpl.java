package com.example.curdspring.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.curdspring.dto.ApiResponse;
import com.example.curdspring.dto.EmployeeDto;
import com.example.curdspring.dto.UpdateEmployeeRequest;
import com.example.curdspring.entity.Employee;
import com.example.curdspring.repository.EmployeeRepository;

@Service
public class EmployeeManagementServiceImpl implements EmployeeManagementService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public List<EmployeeDto> getAllEmployees() {
		return toDtoList(employeeRepository.findAll());
	}

	@Override
	public EmployeeDto getEmployeeById(Long id) {
		Optional<Employee> employee = employeeRepository.findById(id);
		return employee.map(EmployeeDto::from).orElse(null);
	}

	@Override
	public ApiResponse updateEmployee(Long id, UpdateEmployeeRequest request) {
		Optional<Employee> existing = employeeRepository.findById(id);
		if (existing.isEmpty()) {
			return new ApiResponse(false, "Employee not found with ID: " + id);
		}
		Employee employee = existing.get();

		String validationError = validate(request);
		if (validationError != null) {
			return new ApiResponse(false, validationError);
		}

		if (request.getUsername() != null && !request.getUsername().equals(employee.getUsername())) {
			return new ApiResponse(false, "Username cannot be changed");
		}
		if (isChanged(request.getEmail(), employee.getEmail())
				&& employeeRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
			return new ApiResponse(false, "Email already exists");
		}
		if (isChanged(request.getMobileNumber(), employee.getMobileNumber())
				&& employeeRepository.existsByMobileNumberAndIdNot(request.getMobileNumber(), id)) {
			return new ApiResponse(false, "Mobile number already exists");
		}

		employee.setFullName(request.getFullName());
		employee.setEmail(request.getEmail());
		employee.setMobileNumber(request.getMobileNumber());
		employee.setDepartment(request.getDepartment());
		employee.setDesignation(request.getDesignation());
		employee.setStatus(request.getStatus());

		employeeRepository.save(employee);
		return new ApiResponse(true, "Employee updated successfully");
	}

	@Override
	public ApiResponse deleteEmployee(Long id) {
		if (!employeeRepository.existsById(id)) {
			return new ApiResponse(false, "Employee not found with ID: " + id);
		}
		employeeRepository.deleteById(id);
		return new ApiResponse(true, "Employee deleted successfully");
	}

	@Override
	public List<EmployeeDto> searchEmployees(String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return getAllEmployees();
		}
		return toDtoList(employeeRepository.searchByKeyword(escapeLikeKeyword(keyword.trim())));
	}

	@Override
	public List<EmployeeDto> getEmployeesByDepartment(String department) {
		return toDtoList(employeeRepository.findByDepartmentIgnoreCase(department));
	}

	private String validate(UpdateEmployeeRequest request) {
		if (isBlank(request.getFullName())) {
			return "Full name is required";
		}
		if (isBlank(request.getEmail())) {
			return "Email is required";
		}
		if (isBlank(request.getMobileNumber())) {
			return "Mobile number is required";
		}
		if (isBlank(request.getDepartment())) {
			return "Department is required";
		}
		if (isBlank(request.getDesignation())) {
			return "Designation is required";
		}
		if (isBlank(request.getStatus())) {
			return "Status is required";
		}
		return null;
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}

	/** A value only has to be unique when the caller is actually changing it. */
	private boolean isChanged(String newValue, String currentValue) {
		return !newValue.equals(currentValue);
	}

	/** Treats %, _ and \ typed by the user as literals instead of LIKE wildcards. */
	private String escapeLikeKeyword(String keyword) {
		return keyword.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
	}

	private List<EmployeeDto> toDtoList(List<Employee> employees) {
		List<EmployeeDto> dtos = new ArrayList<>();
		for (Employee employee : employees) {
			dtos.add(EmployeeDto.from(employee));
		}
		return dtos;
	}

}
