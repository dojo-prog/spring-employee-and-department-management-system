package com.doj0.employee_and_department_management.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.employee_and_department_management.domain.model.Department;
import com.doj0.employee_and_department_management.domain.model.Employee;
import com.doj0.employee_and_department_management.dto.employee.request.EmployeeSearchRequest;
import com.doj0.employee_and_department_management.dto.employee.request.RegisterEmployeeRequest;
import com.doj0.employee_and_department_management.dto.employee.request.UpdateEmployeeRequest;
import com.doj0.employee_and_department_management.exception.custom.DepartmentNotFoundException;
import com.doj0.employee_and_department_management.exception.custom.DuplicateEmployeeException;
import com.doj0.employee_and_department_management.exception.custom.EmployeeNotFoundException;
import com.doj0.employee_and_department_management.mapper.EmployeeMapper;
import com.doj0.employee_and_department_management.repository.DepartmentRepository;
import com.doj0.employee_and_department_management.repository.EmployeeRepository;
import com.doj0.employee_and_department_management.specification.EmployeeSpecification;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    private final EmployeeMapper employeeMapper; 

    public Page<Employee> getEmployees(
        EmployeeSearchRequest request
    ) {
        Specification<Employee> spec =
            (root, query, cb) -> cb.conjunction();

        if (request.getKeyword() != null &&
            !request.getKeyword().isBlank()
        ) {
            spec = spec.and(
                EmployeeSpecification.hasKeyword(
                    request.getKeyword()
                )
            );
        }

        if (request.getDepartmentId() != null) {
            spec = spec.and(
                EmployeeSpecification.belongsToDepartment(
                    request.getDepartmentId()
                )
            );
        }

        if (request.getEmploymentType() != null) {
            spec = spec.and(
                EmployeeSpecification.belongsToEmploymentType(
                    request.getEmploymentType()
                )
            );
        }

        if (request.getStatus() != null) {
            spec = spec.and(
                EmployeeSpecification.belongsToStatus(
                    request.getStatus()
                )
            );
        }

        if (request.getBeforeHireDateFrom() != null) {
            spec = spec.and(
                EmployeeSpecification.hireDateFrom(
                    request.getBeforeHireDateFrom()
                )
            );
        }

        if (request.getBeforeHireDateTo() != null) {
            spec = spec.and(
                EmployeeSpecification.hireDateTo(
                    request.getBeforeHireDateTo()
                )
            );
        }

        Pageable pageable = PageRequest.of(
            request.getPage(), 
            request.getSize(),
            Sort.by(
                request.getDirection(),
                request.getSortBy().getField()
            )
        );

        return employeeRepository.findAll(pageable);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(UUID id) {
        return employeeRepository.findById(id)
            .orElseThrow(() -> 
                new EmployeeNotFoundException()
            );
    }

    @Transactional
    public Employee registerEmployee(
        RegisterEmployeeRequest request
    ) {
        Department department = departmentRepository.findById(
                request.getDepartmentId()
            )
            .orElseThrow(() ->
                new DepartmentNotFoundException()
            );

        if (employeeRepository.existsByEmailIgnoreCase(
            request.getEmail().trim()
        )) {
            throw new DuplicateEmployeeException(
                "An employee with this email already exists"
            );
        }

        Employee employee = employeeMapper.toEntity(
            request, 
            department
        );

        department.addEmployee(employee);


        return employeeRepository.save(employee);
    }

    @Transactional
    public Employee updateEmployee(
        UUID id,
        UpdateEmployeeRequest request 
    ) {
        Department department = departmentRepository.findById(
                request.getDepartmentId()
            )
            .orElse(null);

        Employee employee = employeeRepository.findById(id)
            .orElseThrow(() ->
                new EmployeeNotFoundException()
            );

        if (employeeRepository.existsByEmailIgnoreCaseAndIdNot(
            request.getEmail().trim(), 
            id
        )) {
            throw new DuplicateEmployeeException(
                "An employee with this email already exists"
            );
        }

        employee.setFirstName(request.getFirstName().trim());
        employee.setLastName(request.getLastName().trim());
        employee.setEmail(request.getEmail().trim().toLowerCase());
        employee.setPhoneNumber(request.getPhoneNumber().trim());
        employee.setJobTitle(request.getJobTitle().trim());
        employee.setEmploymentType(request.getEmploymentType());
        employee.setStatus(request.getStatus());
        employee.setHireDate(request.getHireDate());

        if (department != null) {
            department.addEmployee(employee);
        }

        return employeeRepository.save(employee);
    }

    @Transactional
    public void deleteEmployee(
        UUID id
    ) {
        Employee employee = employeeRepository.findById(id)
            .orElseThrow(() ->
                new EmployeeNotFoundException()
            );

        employee.getDepartment().removeEmployee(employee);

        employeeRepository.delete(employee);
    }
}
