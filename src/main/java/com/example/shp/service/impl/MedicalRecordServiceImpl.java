package com.example.shp.service.impl;

import com.example.shp.model.MedicalRecord;
import com.example.shp.model.Patient;
import com.example.shp.repository.IMedicalRecordRepository;
import com.example.shp.service.IMedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicalRecordServiceImpl implements IMedicalRecordService {

    private final IMedicalRecordRepository medicalRecordRepository;

    @Override
    public List<MedicalRecord> getAll() {
        return medicalRecordRepository.findAll();
    }

    @Override
    public MedicalRecord getById(Long id) {
        return medicalRecordRepository.findById(id).orElse(null);
    }

    @Override
    public MedicalRecord save(MedicalRecord record) {
        return medicalRecordRepository.save(record);
    }

    @Override
    public void delete(Long id) {
        medicalRecordRepository.deleteById(id);
    }

    @Override
    public List<MedicalRecord> getByPatient(Patient patient) {
        return medicalRecordRepository.findByPatient(patient);
    }
}