package com.example.collegeerp.controller;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.collegeerp.entity.Department;
import com.example.collegeerp.service.DepartmentService;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public String listDepartments(Model model) {

        model.addAttribute("departments",
                departmentService.getAllDepartments());

        return "department-list";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {

        model.addAttribute("department", new Department());

        return "department-form";
    }

    @PostMapping("/save")
    public String saveDepartment(
            @Valid @ModelAttribute("department") Department department,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "department-form";
        }

        if (departmentService.existsByDepartmentCode(
                department.getDepartmentCode())
                && department.getId() == null) {

            model.addAttribute("error",
                    "Department code already exists.");

            return "department-form";
        }

        departmentService.saveDepartment(department);

        return "redirect:/departments";
    }
    @GetMapping("/edit/{id}")
    public String editDepartment(@PathVariable Long id,
                                 Model model) {

        Department department = departmentService
                .getDepartmentById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        model.addAttribute("department", department);

        return "department-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable Long id) {

        departmentService.deleteDepartment(id);

        return "redirect:/departments";
    }

}