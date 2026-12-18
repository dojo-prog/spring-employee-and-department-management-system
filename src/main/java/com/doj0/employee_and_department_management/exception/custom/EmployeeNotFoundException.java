package com.doj0.employee_and_department_management.exception.custom;

public class EmployeeNotFoundException 
    extends RuntimeException {

    public EmployeeNotFoundException() {
        super("Employee not found");
    }
}
