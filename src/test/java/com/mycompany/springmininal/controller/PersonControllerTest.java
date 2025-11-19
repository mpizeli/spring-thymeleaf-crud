package com.mycompany.springmininal.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import gov.ypaat.crud.controller.PersonController;
import gov.ypaat.crud.model.Person;
import gov.ypaat.crud.service.PersonService;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.hasSize;

@WebMvcTest(PersonController.class)
class PersonControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PersonService personService;

    @Test
    void listPersons_shouldReturnPersonListView() throws Exception {
        List<Person> people = Arrays.asList(
            new Person(1L, "John", "Doe", "john@example.com", "555-0101", "123 Main St"),
            new Person(2L, "Jane", "Smith", "jane@example.com", "555-0102", "456 Oak Ave")
        );
        when(personService.getPersonList()).thenReturn(people);
        
        mockMvc.perform(get("/persons"))
                .andExpect(status().isOk())
                .andExpect(view().name("person/person_list"))
                .andExpect(model().attributeExists("persons"));
    }

    @Test
    void personDetail_shouldReturnDetailView() throws Exception {
        Person person = new Person(1L, "John", "Doe", "john@example.com", "555-0101", "123 Main St");
        when(personService.getPersonById(1L)).thenReturn(person);
        
        mockMvc.perform(get("/persons/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("person/person_detail"))
                .andExpect(model().attributeExists("person"));
    }

    @Test
    void createPersonForm_shouldReturnCreateView() throws Exception {
        mockMvc.perform(get("/persons/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("person/person_create"))
                .andExpect(model().attributeExists("person"));
    }

    @Test
    void editPersonForm_shouldReturnEditView() throws Exception {
        Person person = new Person(1L, "John", "Doe", "john@example.com", "555-0101", "123 Main St");
        when(personService.getPersonById(1L)).thenReturn(person);
        
        mockMvc.perform(get("/persons/1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("person/person_edit"))
                .andExpect(model().attributeExists("person"));
    }

    @Test
    void deletePerson_shouldRedirectToList() throws Exception {
        mockMvc.perform(post("/persons/1/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/persons"));
    }
}
