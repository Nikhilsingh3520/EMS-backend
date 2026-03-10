package com.example.employeemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
//@CrossOrigin("http://localhost:5173")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // GET ALL
    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    // CREATE
    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return departmentService.saveDepartment(department);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
    }
}
