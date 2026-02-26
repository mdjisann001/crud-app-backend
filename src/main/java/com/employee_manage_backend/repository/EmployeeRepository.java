package com.employee_manage_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.employee_manage_backend.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	boolean existsByEmpId(String empId);
	   boolean existsByEmail(String email);
	 
}
