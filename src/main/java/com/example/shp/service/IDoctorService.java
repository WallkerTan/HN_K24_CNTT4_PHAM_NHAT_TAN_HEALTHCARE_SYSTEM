package com.example.shp.service;

import com.example.shp.dto.DoctorDTO;
import com.example.shp.model.Doctor;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IDoctorService {

    List<Doctor> getAllDoctors();

    Doctor getDoctorById(Long id);
    Doctor updateDoctor(DoctorDTO doctorDTO);
    Doctor saveDoctor(DoctorDTO doctorDTO);
    void deleteDoctor(Long id);
    Doctor loginDoctor(String username, String password);
    Page<Doctor> searchDoctorsByUsername(String username, int page, int size);

    Page<Doctor> searchDoctorsByDepartment(String departmentName, int page, int size);
}