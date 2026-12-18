package com.doj0.employee_and_department_management.exception.custom;

public class DuplicateDepartmentException
    extends RuntimeException {

    public DuplicateDepartmentException() {
        super("This department already exists");
    }

    public DuplicateDepartmentException(String message) {
        super(message);
    }
}
