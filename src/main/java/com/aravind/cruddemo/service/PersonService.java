package com.aravind.cruddemo.service;

import com.aravind.cruddemo.entity.Person;
import com.aravind.cruddemo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PersonService {
    @Autowired
    PersonRepository personRepo;

    public Iterable<Person> getAllPerson(){
        return personRepo.findAll();
    }

    public Person addPerson(Person person){
        return personRepo.save(person);
    }
    public Optional<Person> getPersonById(int pId){
        return personRepo.findById(pId);
    }

    /*public Iterable<Optional<Person>> getPersonByName(String name){
        return personRepo.findByFullName(name);
    }*/


}
