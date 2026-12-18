package com.doj0.employee_and_department_management.exception.custom;

public class DepartmentNotFoundException 
    extends RuntimeException {

    public DepartmentNotFoundException() {
        super("Department not found"); 
    }
}
