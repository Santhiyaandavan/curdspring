package com.example.curdspring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.curdspring.dto.ApiResponse;
import com.example.curdspring.dto.EmployeeDto;
import com.example.curdspring.dto.UpdateEmployeeRequest;
import com.example.curdspring.service.EmployeeManagementService;

@RestController
@CrossOrigin(originPatterns = "http://localhost:*")
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	private EmployeeManagementService employeeManagementService;

	@GetMapping("/all")
	public List<EmployeeDto> getAllEmployees() {
		return employeeManagementService.getAllEmployees();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Object> getEmployeeById(@PathVariable Long id) {
		EmployeeDto employee = employeeManagementService.getEmployeeById(id);
		if (employee == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse(false, "Employee not found with ID: " + id));
		}
		return ResponseEntity.ok(employee);
	}

	@PutMapping("/update/{id}")
	public ApiResponse updateEmployee(@PathVariable Long id, @RequestBody UpdateEmployeeRequest request) {
		return employeeManagementService.updateEmployee(id, request);
	}

	@DeleteMapping("/delete/{id}")
	public ApiResponse deleteEmployee(@PathVariable Long id) {
		return employeeManagementService.deleteEmployee(id);
	}

	@GetMapping("/search")
	public List<EmployeeDto> searchEmployees(@RequestParam(required = false) String keyword) {
		return employeeManagementService.searchEmployees(keyword);
	}

	@GetMapping("/department/{department}")
	public List<EmployeeDto> getEmployeesByDepartment(@PathVariable String department) {
		return employeeManagementService.getEmployeesByDepartment(department);
	}

}
