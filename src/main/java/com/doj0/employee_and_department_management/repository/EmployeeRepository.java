package com.doj0.employee_and_department_management.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.doj0.employee_and_department_management.domain.model.Employee;

public interface EmployeeRepository 
    extends JpaRepository<Employee, UUID>,
    JpaSpecificationExecutor<Employee> {

    boolean existsByEmail(String email);

    boolean existsByEmailNotId(String email, UUID id);
}
