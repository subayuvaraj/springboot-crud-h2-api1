package com.practice.demo_spring.boot.practice.service;

import com.practice.demo_spring.boot.practice.entity.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {

    public Department updateDep(Long departmentID, Department department);

    public Department saveDepartment(Department department);

   public  List<Department> fetchdepartments();

    public Optional<Department> fetchdepartmentByID(Long departmentID);
}
