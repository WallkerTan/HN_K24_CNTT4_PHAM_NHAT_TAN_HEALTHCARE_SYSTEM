package com.example.shp.service;

import com.example.shp.dto.DepartmentDTO;
import com.example.shp.model.Department;

import java.util.List;
import java.util.Optional;

public interface IDepartmentService {

    List<Department> findAll();

    Optional<Department> findById(Long id);

    Department save(DepartmentDTO departmentDTO);

    Department update(DepartmentDTO departmentDTO);

    void deleteById(Long id);
}