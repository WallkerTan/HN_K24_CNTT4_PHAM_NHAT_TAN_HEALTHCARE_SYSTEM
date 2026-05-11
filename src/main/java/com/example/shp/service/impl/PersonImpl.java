package com.example.shp.service.impl;

import com.example.shp.dto.PersonDTO;
import com.example.shp.model.Person;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.shp.repository.IPersonRepository;
import com.example.shp.service.IPersonService;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class PersonImpl implements IPersonService{
    private final IPersonRepository personRepo;


    @Override
    public List<Person> getAllPersons() {
        return personRepo.findAll();
    }

    @Override
    public Person getPersonById(Long id) {
        return personRepo.findById(id).orElse(null);
    }

    @Override
    public Optional<Person> findFirstByOrderByIdDesc() {
        return personRepo.findFirstByOrderByIdDesc();
    }

    @Override
    public Person savePerson(PersonDTO personDTO) {
        return personRepo.save(toPerson(personDTO));
    }

    @Override
    public Person updatePerson(PersonDTO personDTO) {
        return personRepo.save(toPerson(personDTO));
    }

    @Override
    public void deletePerson(Long id) {
        personRepo.deleteById(id);
    }

    @Override
    public Person findByUsername(String username) {
        return personRepo.findByUsername(username).orElseThrow(()-> new RuntimeException("khong tim thay username"));
    }

    @Override
    public Page<Person> searchPersonsByUsername(String username, int page, int size) {
        Pageable  pageable = PageRequest.of(page, size);
        return personRepo.findByUsernameContaining(username, pageable);
    }

    @Override
    public boolean checkEmail(String email) {
        return personRepo.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return personRepo.existsByUsername(username);
    }

    Person toPerson(PersonDTO personDTO) {
        Person person;
        if(personDTO.getId()==null){
            person = new Person();
        }else {
            person = personRepo.findById(personDTO.getId()).orElse(null);
        }
        person.setId(personDTO.getId());
        person.setEmail(personDTO.getEmail());
        person.setPhone(personDTO.getPhone());
        person.setRole(personDTO.getRole());
        person.setUsername(personDTO.getUsername());
        person.setPassword(personDTO.getPassword());
        person.setBalance(personDTO.getBalance());
        person.setFullName(personDTO.getFullName());
        person.setStatus(personDTO.getStatus());
        return person;
    }
}
