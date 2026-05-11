package com.example.shp.repository;

import com.example.shp.model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IMedicineRepository extends JpaRepository<Medicine, Long> {

    List<Medicine> findByNameContainingIgnoreCase(String name);
}