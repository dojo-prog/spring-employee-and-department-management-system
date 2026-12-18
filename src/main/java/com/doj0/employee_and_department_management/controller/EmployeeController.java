package com.doj0.employee_and_department_management.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.employee_and_department_management.dto.employee.request.EmployeeSearchRequest;
import com.doj0.employee_and_department_management.dto.employee.request.RegisterEmployeeRequest;
import com.doj0.employee_and_department_management.dto.employee.request.UpdateEmployeeRequest;
import com.doj0.employee_and_department_management.dto.employee.response.EmployeeResponse;
import com.doj0.employee_and_department_management.mapper.EmployeeMapper;
import com.doj0.employee_and_department_management.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;
    
    @GetMapping
    public ResponseEntity<Page<EmployeeResponse>> getEmployees(
        @Valid @ModelAttribute EmployeeSearchRequest req
    ) {

        return ResponseEntity.ok(
            employeeService
                .getEmployees(req)
                .map(employeeMapper::toResponse)
        );
    }

    @GetMapping("/all")
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {
        return  ResponseEntity.ok(
            employeeService.getAllEmployees()
                .stream()
                .map(employeeMapper::toResponse)
                .toList()  
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(
        @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
            employeeMapper.toResponse(
                employeeService.getEmployeeById(id)
            )
        );
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> registerEmployee(
        @Valid @RequestBody RegisterEmployeeRequest req
    ) { 
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(
                employeeMapper.toResponse(
                    employeeService.registerEmployee(req)
                )
            );
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(
        @PathVariable UUID id,
        @Valid @RequestBody UpdateEmployeeRequest req
    ) { 
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(
                employeeMapper.toResponse(
                    employeeService.updateEmployee(
                        id,
                        req
                    )
                )
            );
    }

    @DeleteMapping("/{id}") 
    public ResponseEntity<Void> deleteEmployee(
        @PathVariable UUID id
    ) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

}
