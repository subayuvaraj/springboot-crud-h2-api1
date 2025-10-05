package com.practice.demo_spring.boot.practice.repositery;

import com.practice.demo_spring.boot.practice.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepositery extends JpaRepository<Department,Long> {

}
