package com.doj0.employee_and_department_management.dto.employee.request;

import java.time.LocalDate;
import java.util.UUID;

import com.doj0.employee_and_department_management.domain.enums.main.EmployeeStatus;
import com.doj0.employee_and_department_management.domain.enums.main.EmploymentType;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterEmployeeRequest {

    @NotNull(message = "Department is required")
    private UUID departmentId;

    @NotBlank(message = "First name cannot be blank")
    @Size(min = 2, max = 150, message = "First name must be between 2 and 150 characters")
    private String firstName;

    @NotBlank(message = "Last name cannot be blank")
    @Size(min = 2, max = 150, message = "Last name must be between 2 and 150 characters")
    private String lastName;

    @Email
    private String email;

    @Size(min = 10, max = 11, message = "Invalid PH phone number")
    private String phoneNumber;

    @NotBlank(message = "Job title is required")
    private String jobTitle;

    @NotNull(message = "Employment type is required")
    private EmploymentType employmentType; 

    private EmployeeStatus status = EmployeeStatus.ACTIVE;

    @NotNull(message = "Hire date is required")
    @PastOrPresent(message = "Hire date cannot be in the future")
    private LocalDate hireDate;
}
