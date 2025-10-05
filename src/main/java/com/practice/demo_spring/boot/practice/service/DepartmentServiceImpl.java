package com.practice.demo_spring.boot.practice.service;

import com.practice.demo_spring.boot.practice.entity.Department;
import com.practice.demo_spring.boot.practice.repositery.DepartmentRepositery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService{
@Autowired
    private DepartmentRepositery departmentrepositery;
    @Override
    public Department saveDepartment(Department department) {
        return departmentrepositery.save(department);
    }

    @Override
    public List<Department> fetchdepartments() {
        return departmentrepositery.findAll();
    }

    @Override
    public Optional<Department> fetchdepartmentByID(Long departmentID) {
        return departmentrepositery.findById(departmentID);
    }

    public Department updateDep(Long departmentID, Department department) {
        Department tempDB=departmentrepositery.findById(departmentID).get();

        if(Objects.nonNull(department.getDepartmentName() )&& !"".equalsIgnoreCase(department.getDepartmentName())){
            tempDB.setDepartmentName(department.getDepartmentName());
        }
        if(Objects.nonNull(department.getDepartmentAddress() )&& !"".equalsIgnoreCase(department.getDepartmentAddress())){
            tempDB.setDepartmentAddress(department.getDepartmentAddress());
        }
        if(Objects.nonNull(department.getDepartmentCode() )&& !"".equalsIgnoreCase(department.getDepartmentCode())){
            tempDB.setDepartmentCode(department.getDepartmentCode());
        }
        return tempDB;
    }
}
