package com.doj0.employee_and_department_management.exception.custom;

public class DuplicateEmployeeException
    extends RuntimeException {

    public DuplicateEmployeeException() {
        super("This employee already exists");
    }

    public DuplicateEmployeeException(String message) {
        super(message);
    }
}
