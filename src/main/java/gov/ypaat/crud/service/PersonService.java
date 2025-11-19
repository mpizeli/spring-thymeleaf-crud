package gov.ypaat.crud.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

import gov.ypaat.crud.model.Person;

/**
 * Service layer for managing Person data
 */
@Service
public class PersonService {
    
    private List<Person> people;
    
    public PersonService() {
        // Initialize with some sample data
        people = new ArrayList<>();
        people.add(new Person(1L, "John", "Doe", "john.doe@example.com", "555-0101", "123 Main St"));
        people.add(new Person(2L, "Jane", "Smith", "jane.smith@example.com", "555-0102", "456 Oak Ave"));
        people.add(new Person(3L, "Bob", "Johnson", "bob.johnson@example.com", "555-0103", "789 Pine Rd"));
        people.add(new Person(4L, "Alice", "Williams", "alice.williams@example.com", "555-0104", "321 Elm St"));
    }
    
    public List<Person> getPersonList() {
        return people;
    }
    
    public Person getPersonById(Long id) {
        return people.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public void addPerson(Person person) {
        people.add(person);
    }
    
    public void updatePerson(Long id, Person updatedPerson) {
        Person person = getPersonById(id);
        if (person != null) {
            person.setFirstName(updatedPerson.getFirstName());
            person.setLastName(updatedPerson.getLastName());
            person.setEmail(updatedPerson.getEmail());
            person.setPhone(updatedPerson.getPhone());
            person.setAddress(updatedPerson.getAddress());
        }
    }
    
    public void deletePerson(Long id) {
        people.removeIf(p -> p.getId().equals(id));
    }
}
