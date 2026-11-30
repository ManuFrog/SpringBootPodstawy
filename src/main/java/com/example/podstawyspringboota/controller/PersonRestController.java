package com.example.podstawyspringboota.controller;

import com.example.podstawyspringboota.model.Person;
import com.example.podstawyspringboota.service.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonRestController {
    private final PersonService personService;

    public PersonRestController(PersonService personService){
        this.personService = personService;
    }

    @GetMapping
    public ResponseEntity<List<Person>> getPeople() {
        return ResponseEntity.ok(personService.getPeople());
    }

    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(
            @PathVariable("index") int index){
        try {
            Person person = personService.getPerson(index);
            return ResponseEntity.ok(person);
        } catch (IndexOutOfBoundsException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Person> addPerson(
            @RequestBody Person person) {

        personService.addPerson(person);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(person);
    }

    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(
            @PathVariable("index") int index,
            @RequestBody Person person){

        try {
            personService.setPerson(index, person);
            return ResponseEntity.ok(person);
        } catch (IndexOutOfBoundsException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<Void> removePerson(
            @PathVariable("index") int index) {

        try {
            personService.removePerson(index);
            return ResponseEntity.noContent().build();
        } catch (IndexOutOfBoundsException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
