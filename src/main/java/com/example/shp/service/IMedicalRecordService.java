package com.example.shp.service;

import com.example.shp.model.MedicalRecord;
import com.example.shp.model.Patient;

import java.util.List;

public interface IMedicalRecordService {

    List<MedicalRecord> getAll();

    MedicalRecord getById(Long id);

    MedicalRecord save(MedicalRecord record);

    void delete(Long id);

    List<MedicalRecord> getByPatient(Patient patient);
}