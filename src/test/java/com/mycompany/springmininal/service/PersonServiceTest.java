package com.mycompany.springmininal.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import gov.ypaat.crud.model.Person;
import gov.ypaat.crud.service.PersonService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PersonServiceTest {

    private PersonService personService;

    @BeforeEach
    void setUp() {
        personService = new PersonService();
    }

    @Test
    void getPersonList_shouldReturnFourPeople() {
        List<Person> people = personService.getPersonList();
        assertEquals(4, people.size());
    }

    @Test
    void getPersonById_shouldReturnPerson() {
        Person person = personService.getPersonById(1L);
        
        assertNotNull(person);
        assertEquals(1L, person.getId());
        assertEquals("John", person.getFirstName());
        assertEquals("Doe", person.getLastName());
    }

    @Test
    void getPersonById_withInvalidId_shouldReturnNull() {
        Person person = personService.getPersonById(999L);
        assertNull(person);
    }

    @Test
    void addPerson_shouldIncreaseListSize() {
        Person newPerson = new Person(5L, "Test", "User", "test@example.com", "555-0000", "Test Address");
        
        int initialSize = personService.getPersonList().size();
        personService.addPerson(newPerson);
        
        assertEquals(initialSize + 1, personService.getPersonList().size());
    }

    @Test
    void updatePerson_shouldModifyPersonData() {
        Person updatedPerson = new Person();
        updatedPerson.setFirstName("Jane");
        updatedPerson.setLastName("Updated");
        updatedPerson.setEmail("updated@example.com");
        updatedPerson.setPhone("555-9999");
        updatedPerson.setAddress("New Address");
        
        personService.updatePerson(1L, updatedPerson);
        
        Person person = personService.getPersonById(1L);
        assertEquals("Jane", person.getFirstName());
        assertEquals("Updated", person.getLastName());
        assertEquals("updated@example.com", person.getEmail());
        assertEquals("555-9999", person.getPhone());
        assertEquals("New Address", person.getAddress());
    }

    @Test
    void deletePerson_shouldRemovePersonFromList() {
        int initialSize = personService.getPersonList().size();
        
        personService.deletePerson(1L);
        
        assertEquals(initialSize - 1, personService.getPersonList().size());
        assertNull(personService.getPersonById(1L));
    }
}
