package com.example.podstawyspringboota.controller;

import com.example.podstawyspringboota.service.PersonService;
import com.example.podstawyspringboota.model.Person;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService){
        this.personService  = personService;
    }

    @GetMapping("/people")
    public String getPeople(Model model){
        model.addAttribute("people", personService.getPeople());

        return "people";
    }

    @GetMapping("/people/{index}")
    public String getPerson(@PathVariable("index") int index, Model model){
        model.addAttribute("person", personService.getPerson(index));

        return "person";
    }

    @GetMapping("/people/add")
    public String addPersonForm(Model model){
        model.addAttribute("person", new Person());

        return "addPerson";
    }

    @PostMapping("/people/add")
    public String addPerson(@ModelAttribute Person person){
        personService.addPerson(person);
        return "redirect:/people";
    }

}
