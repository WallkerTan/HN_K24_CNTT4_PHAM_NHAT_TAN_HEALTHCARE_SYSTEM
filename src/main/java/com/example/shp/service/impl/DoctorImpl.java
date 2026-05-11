package com.example.shp.service.impl;

import com.example.shp.dto.DoctorDTO;
import com.example.shp.model.Department;
import com.example.shp.model.Doctor;
import com.example.shp.repository.IDepartmentRepository;
import com.example.shp.repository.IDoctorRepository;
import com.example.shp.service.IDoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorImpl implements IDoctorService {

    private final IDoctorRepository doctorRepository;
    private final IDepartmentRepository departmentRepository;

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    @Override
    public Doctor updateDoctor(DoctorDTO doctorDTO) {
        return doctorRepository.save(toDoctor(doctorDTO));
    }

    @Override
    public Doctor saveDoctor(DoctorDTO doctorDTO) {
        return doctorRepository.save(toDoctor(doctorDTO));
    }

    @Override
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    @Override
    public Doctor loginDoctor(String username, String password) {
        return doctorRepository.findByUsernameAndPassword(username,password);
    }

    @Override
    public Page<Doctor> searchDoctorsByUsername(String username, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return doctorRepository.findByUsernameContaining(username, pageable);
    }

    @Override
    public Page<Doctor> searchDoctorsByDepartment(String departmentName, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return doctorRepository.findByDepartment_NameContaining(departmentName,pageable);
    }
    private Doctor toDoctor(DoctorDTO dto) {
        Doctor doctor = new Doctor(); // luôn tạo mới khi register

        doctor.setFullName(dto.getFullName());
        doctor.setUsername(dto.getUsername());
        doctor.setPassword(dto.getPassword());
        doctor.setPhone(dto.getPhone());
        doctor.setEmail(dto.getEmail());
        doctor.setBalance(dto.getBalance());
        doctor.setRole(dto.getRole());
        doctor.setStatus(dto.getStatus());

        doctor.setEducation(dto.getEducation());
        doctor.setExperience(dto.getExperience());

        Department department = departmentRepository
                .findById(dto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        doctor.setDepartment(department);

        return doctor;
    }
}
