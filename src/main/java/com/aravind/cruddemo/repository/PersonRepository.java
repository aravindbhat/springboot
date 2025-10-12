package com.aravind.cruddemo.repository;

import com.aravind.cruddemo.entity.Person;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonRepository extends CrudRepository<Person,Integer> {
    //Iterable<Optional<Person>> findByFullName(String fullName);
}
