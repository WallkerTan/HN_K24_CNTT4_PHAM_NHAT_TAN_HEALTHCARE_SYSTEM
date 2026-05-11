package com.example.shp.service.impl;

import com.example.shp.dto.DepartmentDTO;
import com.example.shp.model.Department;
import com.example.shp.repository.IDepartmentRepository;
import com.example.shp.service.IDepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentImpl implements IDepartmentService {

    private final IDepartmentRepository departmentRepository;

    @Override
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    @Override
    public Optional<Department> findById(Long id) {
        return departmentRepository.findById(id);
    }

    @Override
    public Department save(DepartmentDTO departmentDTO) {
        return departmentRepository.save(toEntity(departmentDTO));
    }

    @Override
    public Department update(DepartmentDTO departmentDTO) {
        return departmentRepository.save(toEntity(departmentDTO));
    }

    @Override
    public void deleteById(Long id) {
        departmentRepository.deleteById(id);
    }

    Department toEntity(DepartmentDTO departmentDTO) {
        Department department;
        if(departmentDTO.getId()==null){
            department = new Department();
        }else {
            department = departmentRepository.findById(departmentDTO.getId()).orElse(null);
        }
        department.setName(departmentDTO.getName());
        department.setIsActive(departmentDTO.getIsActive());
        return department;
    }
}
