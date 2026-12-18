package com.doj0.employee_and_department_management.dto.employee.response;

import java.time.LocalDate;

import com.doj0.employee_and_department_management.domain.enums.main.EmployeeStatus;
import com.doj0.employee_and_department_management.domain.enums.main.EmploymentType;

public record EmployeeReference(
    String firstName, 
    String lastName,
    String email,
    String phoneNumber,
    String jobTitle,
    
    EmploymentType employmentType,
    EmployeeStatus status, 
    
    LocalDate hireDate
) {}