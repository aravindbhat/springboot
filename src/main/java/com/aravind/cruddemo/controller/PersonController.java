package com.aravind.cruddemo.controller;

import com.aravind.cruddemo.entity.Person;
import com.aravind.cruddemo.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class PersonController {

    @Autowired
    PersonService personService;

    @GetMapping("/person/healthcheck")
    public String healthcheck(){
        System.out.println("PersonController Is healthy!!!!");
        return "HEALTHY!!!!!!";
    }
    @GetMapping("/getpersons")
    public Iterable<Person> getAllPerson(){
        return personService.getAllPerson();
    }

    @PostMapping("/addperson")
    public Person addPerson(@RequestBody Person person){
        return personService.addPerson(person);
    }

    @GetMapping("/getpersonbyid/{id}")
    public Optional<Person> getPersonById(@PathVariable("id") int pId){
        return personService.getPersonById(pId);
    }

   /* @GetMapping("/getpersonbyname")
    public Iterable<Optional<Person>> getPersonByName(@RequestParam("name") String name){
        return personService.getPersonByName(name);
    }*/
}
