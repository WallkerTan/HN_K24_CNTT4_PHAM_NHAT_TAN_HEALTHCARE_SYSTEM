package com.example.shp.service.impl;

import com.example.shp.model.CurrentPerson;
import com.example.shp.model.Person;
import com.example.shp.repository.ICurrentPersonRepository;
import com.example.shp.repository.IPersonRepository;
import com.example.shp.service.ICurrentPersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrentPersonImpl implements ICurrentPersonService {

    private final ICurrentPersonRepository currentPersonRepository;
    private final IPersonRepository personRepository;

    @Override
    public void login(Person person) {

        currentPersonRepository.deleteAll();

        CurrentPerson currentPerson = new CurrentPerson();

        currentPerson.setPersonId(person.getId());

        currentPersonRepository.save(currentPerson);
    }
    @Override
    public Person getCurrentPerson() {

        CurrentPerson currentPerson =
                currentPersonRepository.findTopByOrderByIdDesc();

        if(currentPerson == null) {
            return null;
        }

        return personRepository
                .findById(currentPerson.getPersonId())
                .orElse(null);
    }

    @Override
    public void logout() {
        currentPersonRepository.deleteAllCurrent();
    }
}