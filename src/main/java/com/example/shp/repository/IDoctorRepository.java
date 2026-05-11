package com.example.shp.repository;

import com.example.shp.model.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDoctorRepository extends JpaRepository<Doctor, Long> {

    Page<Doctor> findByUsernameContaining(String username, Pageable pageable);
    Doctor findByUsername(String username);
    Boolean existsByUsername(String username);
    Page<Doctor> findByDepartment_NameContaining(String name, Pageable pageable);
    Doctor findByUsernameAndPassword(String username, String password);
}
