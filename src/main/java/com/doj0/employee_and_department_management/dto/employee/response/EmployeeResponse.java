package com.doj0.employee_and_department_management.dto.employee.response;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

import com.doj0.employee_and_department_management.domain.enums.main.EmployeeStatus;
import com.doj0.employee_and_department_management.domain.enums.main.EmploymentType;
import com.doj0.employee_and_department_management.dto.department.response.DepartmentReference;

public record EmployeeResponse(
    UUID id, 
    
    DepartmentReference department, 
    
    String firstName,
    String lastName,
    String email,
    String phoneNumber,
    String jobTitle,
    
    EmploymentType employmentType,
    EmployeeStatus status, 
    
    LocalDate hireDate, 
    
    Instant createdAt,
    Instant updatedAt    
) {}
