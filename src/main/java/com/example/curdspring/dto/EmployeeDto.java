package com.example.curdspring.dto;

import com.example.curdspring.entity.Employee;

/**
 * Employee view for list/detail responses. Deliberately excludes the password.
 */
public class EmployeeDto {

	private Long id;
	private String fullName;
	private String email;
	private String mobileNumber;
	private String username;
	private String department;
	private String designation;
	private String status;

	public EmployeeDto() {
	}

	public static EmployeeDto from(Employee employee) {
		EmployeeDto dto = new EmployeeDto();
		dto.setId(employee.getId());
		dto.setFullName(employee.getFullName());
		dto.setEmail(employee.getEmail());
		dto.setMobileNumber(employee.getMobileNumber());
		dto.setUsername(employee.getUsername());
		dto.setDepartment(employee.getDepartment());
		dto.setDesignation(employee.getDesignation());
		dto.setStatus(employee.getStatus());
		return dto;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
