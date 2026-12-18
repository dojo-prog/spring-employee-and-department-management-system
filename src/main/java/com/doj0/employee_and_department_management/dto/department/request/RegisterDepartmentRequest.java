package com.doj0.employee_and_department_management.dto.department.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterDepartmentRequest {
    
    @NotBlank(message = "Deparment name cannot be blank")
    @Size(min = 2, max = 150, message = "Department name must be between 2 and 150 characters")
    private String name;

    @Size(max = 500, message = "Department description cannot exceed 500 characters")
    private String description;
    
    @Size(max = 1000, message = "Deparment location cannot exceed 1000 characters")
    private String location;
}
