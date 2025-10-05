package com.practice.demo_spring.boot.practice.controller;

import com.practice.demo_spring.boot.practice.entity.Department;
import com.practice.demo_spring.boot.practice.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController

public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;
    @PostMapping("/deps")
    public Department saveDep(@RequestBody Department department){
        departmentService.saveDepartment(department);
return department;
    }
    @GetMapping("/deps")
    public List<Department> fetchdepartments(){
        return departmentService.fetchdepartments();
    }
    @GetMapping("/deps/{ID}")
    public Optional<Department> fetchDepartmentById(@PathVariable("ID") Long DepartmentID){
        return departmentService.fetchdepartmentByID(DepartmentID);
    }
    @PutMapping("/deps/{ID}")
    public Department updateDep(@PathVariable("ID") Long departmentID, @RequestBody Department department){
     return departmentService.updateDep(departmentID,department);
    }
}
