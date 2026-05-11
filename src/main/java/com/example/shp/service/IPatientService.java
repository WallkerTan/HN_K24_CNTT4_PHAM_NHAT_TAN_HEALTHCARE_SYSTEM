package com.example.shp.service;

import com.example.shp.dto.PatientDTO;
import com.example.shp.model.Patient;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

public interface IPatientService {

    List<Patient> findAll();

    Patient findById(Long id);

    Patient LoginPatient(String username, String password);
    Patient save(PatientDTO patientDTO);
    Patient update(PatientDTO patientDTO);
    void deleteById(Long id);
}