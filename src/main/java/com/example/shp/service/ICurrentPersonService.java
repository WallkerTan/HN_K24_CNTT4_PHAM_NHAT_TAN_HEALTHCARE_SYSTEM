package com.example.shp.service;

import com.example.shp.model.Person;

public interface ICurrentPersonService {
    void login(Person person);
    Person getCurrentPerson();
    void logout();
}
