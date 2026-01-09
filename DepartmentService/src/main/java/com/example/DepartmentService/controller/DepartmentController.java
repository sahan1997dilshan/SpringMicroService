package com.example.DepartmentService.controller;

import com.example.DepartmentService.dto.DepartmentDTO;
import com.example.DepartmentService.entity.Department;
import com.example.DepartmentService.service.DepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

@RestController
@RequestMapping(path = "/department")
@CrossOrigin
public class DepartmentController {
    @Autowired
    DepService depService;

    @PostMapping(path = "/add")
    public ResponseEntity<DepartmentDTO> addDepartment(@RequestBody DepartmentDTO departmentDTO) {
        DepartmentDTO savedDepDto = depService.setDepartment(departmentDTO);
        return ResponseEntity.ok().body(savedDepDto);
    }

    @GetMapping("{dep_code}")
    public ResponseEntity<DepartmentDTO> getDepartment(@PathVariable String dep_code) {
        DepartmentDTO getDepDto = depService.findDepartment(dep_code);
        return ResponseEntity.ok().body(getDepDto);
    }
}
