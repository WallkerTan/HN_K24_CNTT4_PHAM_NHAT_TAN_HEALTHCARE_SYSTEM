package com.example.shp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.shp.model.Person;

import java.util.Optional;

public interface IPersonRepository extends JpaRepository<Person,Long> {
    Page<Person> findByUsernameContaining(String username,Pageable pageable);
    Boolean existsByUsername(String name);
    Optional<Person> findByUsername(String username);
    Optional<Person> findFirstByOrderByIdDesc();
    boolean existsByEmail(String email);
}
