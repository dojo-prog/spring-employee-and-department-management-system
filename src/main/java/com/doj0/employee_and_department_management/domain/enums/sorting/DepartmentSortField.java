package com.doj0.employee_and_department_management.domain.enums.sorting;

public enum DepartmentSortField {

    NAME("name"), 
    CREATED_AT("createdAt");

    private String field;
    
    DepartmentSortField(
        String field 
    ) {
        this.field = field;
    }

    public String getField() {
        return  field;
    }
}
