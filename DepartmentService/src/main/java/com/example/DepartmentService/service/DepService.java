package com.example.DepartmentService.service;

import com.example.DepartmentService.dto.DepartmentDTO;

public interface DepService {
    public DepartmentDTO setDepartment(DepartmentDTO dto);

    DepartmentDTO findDepartment(String depCode);
}
