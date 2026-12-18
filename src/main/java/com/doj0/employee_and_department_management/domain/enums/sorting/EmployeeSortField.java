package com.doj0.employee_and_department_management.domain.enums.sorting;

public enum EmployeeSortField {

    NAME("firstName"), 
    HIRE_DATE("hireDate"),
    CREATED_AT("createdAt");

    private String field;
    
    EmployeeSortField(
        String field 
    ) {
        this.field = field;
    }

    public String getField() {
        return  field;
    }
    
}
