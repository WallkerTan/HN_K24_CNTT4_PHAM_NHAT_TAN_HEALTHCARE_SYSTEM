package com.example.shp.repository;

import com.example.shp.model.CurrentPerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICurrentPersonRepository
        extends JpaRepository<CurrentPerson, Integer> {

        CurrentPerson findTopByOrderByIdDesc();

}