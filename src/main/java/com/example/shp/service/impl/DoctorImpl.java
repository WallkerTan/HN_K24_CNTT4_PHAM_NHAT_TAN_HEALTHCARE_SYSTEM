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
    public Page<Doctor> searchDoctorsByUsername(String username, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return doctorRepository.findByUsernameContaining(username, pageable);
    }

    @Override
    public Page<Doctor> searchDoctorsByDepartment(String departmentName, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return doctorRepository.findByDepartment_NameContaining(departmentName,pageable);
    }

    private Doctor toDoctor(DoctorDTO doctorDTO) {
        Doctor doctor;
        if(doctorDTO.getId()==null){
            doctor = new Doctor();
        }else{
            doctor = doctorRepository.findById(doctorDTO.getId()).orElse(null);
        }

        doctor.setFullName(doctorDTO.getFullName());
        doctor.setUsername(doctorDTO.getUsername());
        doctor.setPassword(doctorDTO.getPassword());
        doctor.setPhone(doctorDTO.getPhone());
        doctor.setEmail(doctorDTO.getEmail());
        doctor.setBalance(doctorDTO.getBalance());
        doctor.setRole(doctorDTO.getRole());
        doctor.setStatus(doctorDTO.getStatus());

        doctor.setEducation(doctorDTO.getEducation());
        doctor.setExperience(doctorDTO.getExperience());

        Department department = departmentRepository
                .findById(doctorDTO.getDepartmentId())
                .orElseThrow();

        doctor.setDepartment(department);
        return doctor;
    }
}
