/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gov.ypaat.crud.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import gov.ypaat.crud.model.Person;
import gov.ypaat.crud.service.PersonService;

import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Controller for managing Person-related web requests
 * 
 * @author nekta
 */
@Controller
public class PersonController {
    
    @Autowired
    private PersonService personService;

    @GetMapping("/persons")
    public String listPersons(Model model) {
        List<Person> persons = personService.getPersonList();
        model.addAttribute("persons", persons);
        return "person/person_list";
    }
    
    @GetMapping("/persons/{id}")
    public String personDetail(@PathVariable Long id, Model model) {
        Person person = personService.getPersonById(id);
        if (person == null) {
            return "redirect:/persons";
        }
        model.addAttribute("person", person);
        return "person/person_detail";
    }
    
    @GetMapping("/persons/{id}/edit")
    public String editPersonForm(@PathVariable Long id, Model model) {
        Person person = personService.getPersonById(id);
        if (person == null) {
            return "redirect:/persons";
        }
        model.addAttribute("person", person);
        return "person/person_edit";
    }
    
    @PostMapping("/persons/{id}")
    public String updatePerson(@PathVariable Long id, @ModelAttribute Person person) {
        personService.updatePerson(id, person);
        return "redirect:/persons";
    }
    
    @GetMapping("/persons/new")
    public String createPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "person/person_create";
    }
    
    @PostMapping("/persons/new")
    public String createPerson(@ModelAttribute Person person) {
        // Generate new ID
        Long newId = personService.getPersonList().stream()
                .mapToLong(Person::getId)
                .max()
                .orElse(0L) + 1;
        person.setId(newId);
        personService.addPerson(person);
        return "redirect:/persons";
    }
    
    @PostMapping("/persons/{id}/delete")
    public String deletePerson(@PathVariable Long id) {
        personService.deletePerson(id);
        return "redirect:/persons";
    }
}
