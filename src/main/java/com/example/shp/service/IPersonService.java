package com.example.shp.service;

import com.example.shp.dto.PersonDTO;
import com.example.shp.model.Doctor;
import com.example.shp.model.Person;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface IPersonService {

    List<Person> getAllPersons();

    Person getPersonById(Long id);
    Optional<Person> findFirstByOrderByIdDesc();
    Person savePerson(PersonDTO personDTO);
    Person updatePerson(PersonDTO personDTO);
    void deletePerson(Long id);

    Person findByUsername(String username);
    Page<Person> searchPersonsByUsername(String username, int page, int size);
    boolean checkEmail(String email);
    boolean existsByUsername(String username);
}
