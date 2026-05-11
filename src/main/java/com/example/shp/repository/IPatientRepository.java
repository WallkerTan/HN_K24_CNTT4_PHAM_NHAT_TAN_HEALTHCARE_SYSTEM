package com.example.shp.repository;

import com.example.shp.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPatientRepository extends JpaRepository<Patient, Long> {

    Patient findByUsernameAndPassword(String username, String password);
}
