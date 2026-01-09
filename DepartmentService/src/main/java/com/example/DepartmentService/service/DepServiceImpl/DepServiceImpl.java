package com.example.DepartmentService.service.DepServiceImpl;

import com.example.DepartmentService.dto.DepartmentDTO;
import com.example.DepartmentService.entity.Department;
import com.example.DepartmentService.repo.DeparmetnRepo;
import com.example.DepartmentService.service.DepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepServiceImpl implements DepService {
    @Autowired
    private DeparmetnRepo deparmetnRepo;

    @Override
    public DepartmentDTO setDepartment(DepartmentDTO dto) {

        Department department = new Department(
                dto.getId(),
                dto.getName(),
                dto.getDescription(),
                dto.getCode()
        );
        deparmetnRepo.save(department);

        DepartmentDTO departmentDTO = new DepartmentDTO(
                department.getId(),
                department.getName(),
                department.getDescription(),
                department.getCode()
        );
        return departmentDTO;
    }

    @Override
    public DepartmentDTO findDepartment(String depCode) {
        Department department = deparmetnRepo.findAllByCode(depCode);
        DepartmentDTO departmentDTO = new DepartmentDTO(
                department.getId(),
                department.getName(),
                department.getDescription(),
                department.getCode()
        );
        return departmentDTO;
    }
}
