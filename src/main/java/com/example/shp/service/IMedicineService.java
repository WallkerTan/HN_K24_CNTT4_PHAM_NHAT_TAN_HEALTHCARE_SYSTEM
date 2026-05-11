package com.example.shp.service;

import com.example.shp.model.Medicine;

import java.util.List;

public interface IMedicineService {

    List<Medicine> getAll();

    Medicine getById(Long id);

    Medicine save(Medicine medicine);

    void delete(Long id);

    List<Medicine> searchByName(String name);
}
