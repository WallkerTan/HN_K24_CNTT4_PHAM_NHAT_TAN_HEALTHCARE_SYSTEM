package com.example.shp.service.impl;

import com.example.shp.dto.PatientDTO;
import com.example.shp.model.Patient;
import com.example.shp.repository.IPatientRepository;
import com.example.shp.service.IPatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class PatientImpl implements IPatientService {
    private final IPatientRepository patientRepository;
    @Override
    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    @Override
    public Patient findById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    @Override
    public Patient LoginPatient(String username, String password) {
        return patientRepository.findByUsernameAndPassword(username, password);
    }

    @Override
    public Patient save(PatientDTO patientDTO) {
        return patientRepository.save(toPatient(patientDTO));
    }

    @Override
    public Patient update(PatientDTO patientDTO) {
        return patientRepository.save(toPatient(patientDTO));
    }

    @Override
    public void deleteById(Long id) {
        patientRepository.deleteById(id);
    }

    Patient toPatient(PatientDTO patientDTO) {
        Patient patient = new Patient();

        patient.setFullName(patientDTO.getFullName());
        patient.setUsername(patientDTO.getUsername());
        patient.setPassword(patientDTO.getPassword());
        patient.setPhone(patientDTO.getPhone());
        patient.setEmail(patientDTO.getEmail());
        patient.setBalance(patientDTO.getBalance());
        patient.setRole(patientDTO.getRole());
        patient.setStatus(patientDTO.getStatus());

        patient.setAddress(patientDTO.getAddress());
        patient.setBloodType(patientDTO.getBloodType());
        patient.setAddress(patientDTO.getAddress());
        return patient;
    }
}
