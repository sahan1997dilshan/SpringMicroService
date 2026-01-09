package com.example.DepartmentService.repo;

import com.example.DepartmentService.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeparmetnRepo extends JpaRepository<Department, Long> {
    Department findAllByCode(String code);
}
