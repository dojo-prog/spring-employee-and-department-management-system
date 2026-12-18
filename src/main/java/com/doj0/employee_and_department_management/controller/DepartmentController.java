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

import com.doj0.employee_and_department_management.dto.department.request.DepartmentSearchRequest;
import com.doj0.employee_and_department_management.dto.department.request.RegisterDepartmentRequest;
import com.doj0.employee_and_department_management.dto.department.request.UpdateDepartmentRequest;
import com.doj0.employee_and_department_management.dto.department.response.DepartmentResponse;
import com.doj0.employee_and_department_management.mapper.DepartmentMapper;
import com.doj0.employee_and_department_management.service.DepartmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;
    private final DepartmentMapper departmentMapper;

    @GetMapping
    public ResponseEntity<Page<DepartmentResponse>> getDepartments(
        @Valid @ModelAttribute DepartmentSearchRequest req
    ) {

        return ResponseEntity.ok(
            departmentService
                .getDepartments(req)
                .map(departmentMapper::toResponse)
        );
    }

    @GetMapping("/all")
    public ResponseEntity<List<DepartmentResponse>> getAllDepartments() {
        return  ResponseEntity.ok(
            departmentService.getAllDepartments()
                .stream()
                .map(departmentMapper::toResponse)
                .toList()  
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponse> getDepartmentById(
        @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
            departmentMapper.toResponse(
                departmentService.getDepartmentById(id)
            )
        );
    }

    @PostMapping
    public ResponseEntity<DepartmentResponse> registerDepartment(
        @Valid @RequestBody RegisterDepartmentRequest req
    ) { 
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(
                departmentMapper.toResponse(
                    departmentService.registerDepartment(req)
                )
            );
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponse> updateDepartment(
        @PathVariable UUID id,
        @Valid @RequestBody UpdateDepartmentRequest req
    ) { 
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(
                departmentMapper.toResponse(
                    departmentService.updateDepartment(
                        id,
                        req
                    )
                )
            );
    }

    @DeleteMapping("/{id}") 
    public ResponseEntity<Void> deleteDepartment(
        @PathVariable UUID id
    ) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

}
