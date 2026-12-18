package com.doj0.employee_and_department_management.domain.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.generator.EventType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "departments")
@Getter
@Setter
@NoArgsConstructor
public class Department {

    @Id
    @Generated(event = EventType.INSERT)
    private UUID id; 

    @Column(nullable = false, length = 150)
    private String name;
    @Column(nullable = false, length = 255)
    private String code; 
    private String description;
    private String location;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @OneToMany(mappedBy = "department")
    private List<Employee> employees = new ArrayList<>();


    // Helpers
    
    public void addEmployee(Employee employee) {

        if (employee == null) {
            throw new IllegalArgumentException(
                "Employee cannot be null"
            );
        }

        if (employees.contains(employee)) return; 

        Department previous = employee.getDepartment();

        if (previous != null) {
            previous.removeEmployee(employee);
        }

        employees.add(employee);
        employee.setDepartment(this);
    }

    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.setDepartment(null);
        }
    }


}
