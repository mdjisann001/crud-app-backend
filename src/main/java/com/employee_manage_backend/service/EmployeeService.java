package com.employee_manage_backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.employee_manage_backend.dto.EmployeeRequest;
import com.employee_manage_backend.dto.EmployeeResponse;
import com.employee_manage_backend.entity.Employee;
import com.employee_manage_backend.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	private final EmployeeRepository employeeRepository;

	
	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	public List<EmployeeResponse> getAllEmployees(){
		return employeeRepository.findAll()
				.stream().map(EmployeeResponse::from)
				.collect(Collectors.toList());
	}
	
	public EmployeeResponse getEmployeeByEmpId(Long id) {
	    Employee Emp=employeeRepository.findById(id)
	    		.orElseThrow(()->new RuntimeException("Employee not with id:"+id));
	    return EmployeeResponse.from(Emp);
	}
	
	@Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request)	{
		if(employeeRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		if(employeeRepository.existsByEmpId(request.getEmpId())) {
			throw new RuntimeException("Employee ID already exists");
		}
		Employee emp = new Employee();
		mapRequestToEntity(request , emp);
		emp = employeeRepository.save(emp);
        return EmployeeResponse.from(emp);
	}
	
	@Transactional
	public EmployeeResponse updateEmployee(Long id , EmployeeRequest request) {
		Employee emp=employeeRepository.findById(id)
		.orElseThrow(()-> new RuntimeException("Employee not found with id:"+id));
		mapRequestToEntity(request, emp);
		emp =employeeRepository.save(emp);
	return EmployeeResponse.from(emp);
		
	}
	
	@Transactional
	public void deleteById(Long empId) {
		if(!employeeRepository.existsById(empId)) {
			throw new RuntimeException("Employee not found with id:"+empId);
		}
		employeeRepository.deleteById(empId);
	}
	
	private void mapRequestToEntity(EmployeeRequest request, Employee emp) {
        emp.setUsername(request.getUsername());
        emp.setEmail(request.getEmail());
        emp.setEmpId(request.getEmpId());
        emp.setPassword(request.getPassword());
        emp.setDesignation(request.getDesignation());
        emp.setAge(request.getAge());
        emp.setDateOfJoining(request.getDateOfJoining());
    }


}

