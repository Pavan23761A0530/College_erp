package com.example.collegeerp.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Department name is required")
    @Size(min = 3, max = 100,
            message = "Department name must be between 3 and 100 characters")
    @Column(nullable = false)
    private String departmentName;

    @NotBlank(message = "Department code is required")
    @Pattern(regexp = "^[A-Z]{2,10}$",
            message = "Department code must contain only uppercase letters (Example: CSE)")
    @Column(nullable = false, unique = true)
    private String departmentCode;

    @NotBlank(message = "HOD name is required")
    @Size(min = 3, max = 100,
            message = "HOD name must be between 3 and 100 characters")
    @Column(nullable = false)
    private String hodName;

    private LocalDateTime createdAt;

    public Department() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public String getHodName() {
        return hodName;
    }

    public void setHodName(String hodName) {
        this.hodName = hodName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}