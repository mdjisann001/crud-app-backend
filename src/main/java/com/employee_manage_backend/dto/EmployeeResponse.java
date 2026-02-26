package com.employee_manage_backend.dto;

import java.time.LocalDate;

import com.employee_manage_backend.entity.Employee;

public class EmployeeResponse {
	
    private Long id;
	private String username;
    private String email;
    private String password;
    private String empId;
    private String designation;
    private Integer age;
    private LocalDate dateOfJoining;  
    
	public Long getId() {
		return id;
	}
   
	public void setId(Long id) {
		this.id=id;
	}
	
	public String getUsername() {
		return username;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public LocalDate getDateOfJoining() {
		return dateOfJoining;
	}
	public void setDateOfJoining(LocalDate dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}
	
	  public static EmployeeResponse from(Employee employee) {
	        EmployeeResponse response = new EmployeeResponse();
	        response.setUsername(employee.getUsername());
	        response.setId(employee.getId());
	        response.setEmail(employee.getEmail());
	        response.setEmpId(employee.getEmpId());
	        response.setPassword(employee.getPassword());
	        response.setDesignation(employee.getDesignation());
	        response.setAge(employee.getAge());
	        response.setDateOfJoining(employee.getDateOfJoining());
	        return response;
	    }

    
    
}
