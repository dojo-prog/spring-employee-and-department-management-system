package com.doj0.employee_and_department_management.dto.employee.request;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.data.domain.Sort;

import com.doj0.employee_and_department_management.domain.enums.main.EmployeeStatus;
import com.doj0.employee_and_department_management.domain.enums.main.EmploymentType;
import com.doj0.employee_and_department_management.domain.enums.sorting.EmployeeSortField;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeSearchRequest {

    private String keyword; 

    private UUID departmentId;

    private EmploymentType employmentType; 

    private EmployeeStatus status; 

    private LocalDate beforeHireDateFrom;

    private LocalDate beforeHireDateTo; 

    private int page = 0; 

    private int size = 10; 

    private EmployeeSortField sortBy = EmployeeSortField.CREATED_AT;

    private Sort.Direction direction = Sort.Direction.DESC;
}
