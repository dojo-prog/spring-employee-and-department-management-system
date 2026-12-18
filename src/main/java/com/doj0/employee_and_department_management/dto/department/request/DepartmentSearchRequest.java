package com.doj0.employee_and_department_management.dto.department.request;

import org.springframework.data.domain.Sort;

import com.doj0.employee_and_department_management.domain.enums.sorting.DepartmentSortField;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepartmentSearchRequest {

    private String keyword; 

    private int page = 0; 
    
    private int size = 10;

    private DepartmentSortField sortBy = DepartmentSortField.CREATED_AT;

    private Sort.Direction direction = Sort.Direction.DESC;
}
