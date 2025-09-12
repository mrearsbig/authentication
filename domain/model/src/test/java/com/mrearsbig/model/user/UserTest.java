package com.mrearsbig.model.user;

import com.mrearsbig.model.role.Role;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testNoArgsConstructorAndSettersAndGetters() {
        User user = new User();
        UUID id = UUID.randomUUID();
        String firstName = "John";
        String lastName = "Doe";
        String document = "12345678";
        LocalDate birthdate = LocalDate.of(1990, 1, 1);
        String address = "123 Main St";
        String phoneNumber = "555-1234";
        String email = "john.doe@example.com";
        String password = "password";
        Double baseSalary = 50000.0;
        Role role = new Role();

        user.setId(id);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setDocument(document);
        user.setBirthdate(birthdate);
        user.setAddress(address);
        user.setPhoneNumber(phoneNumber);
        user.setEmail(email);
        user.setPassword(password);
        user.setBaseSalary(baseSalary);
        user.setRole(role);

        assertEquals(id, user.getId());
        assertEquals(firstName, user.getFirstName());
        assertEquals(lastName, user.getLastName());
        assertEquals(document, user.getDocument());
        assertEquals(birthdate, user.getBirthdate());
        assertEquals(address, user.getAddress());
        assertEquals(phoneNumber, user.getPhoneNumber());
        assertEquals(email, user.getEmail());
        assertEquals(password, user.getPassword());
        assertEquals(baseSalary, user.getBaseSalary());
        assertEquals(role, user.getRole());
    }

    @Test
    void testAllArgsConstructor() {
        UUID id = UUID.randomUUID();
        String firstName = "Jane";
        String lastName = "Smith";
        String document = "87654321";
        LocalDate birthdate = LocalDate.of(1985, 5, 20);
        String address = "456 Elm St";
        String phoneNumber = "555-5678";
        String email = "jane.smith@example.com";
        String password = "secure";
        Double baseSalary = 60000.0;
        Role role = new Role();

        User user = new User(id, firstName, lastName, document, birthdate, address, phoneNumber, email, password, baseSalary, role);

        assertEquals(id, user.getId());
        assertEquals(firstName, user.getFirstName());
        assertEquals(lastName, user.getLastName());
        assertEquals(document, user.getDocument());
        assertEquals(birthdate, user.getBirthdate());
        assertEquals(address, user.getAddress());
        assertEquals(phoneNumber, user.getPhoneNumber());
        assertEquals(email, user.getEmail());
        assertEquals(password, user.getPassword());
        assertEquals(baseSalary, user.getBaseSalary());
        assertEquals(role, user.getRole());
    }

    @Test
    void testBuilderAndToBuilder() {
        UUID id = UUID.randomUUID();
        String firstName = "Alice";
        String lastName = "Johnson";
        String document = "11223344";
        LocalDate birthdate = LocalDate.of(2000, 12, 31);
        String address = "789 Oak St";
        String phoneNumber = "555-9999";
        String email = "alice.johnson@example.com";
        String password = "alicepass";
        Double baseSalary = 70000.0;
        Role role = new Role();

        User user = User.builder()
                .id(id)
                .firstName(firstName)
                .lastName(lastName)
                .document(document)
                .birthdate(birthdate)
                .address(address)
                .phoneNumber(phoneNumber)
                .email(email)
                .password(password)
                .baseSalary(baseSalary)
                .role(role)
                .build();

        assertEquals(id, user.getId());
        assertEquals(firstName, user.getFirstName());
        assertEquals(lastName, user.getLastName());
        assertEquals(document, user.getDocument());
        assertEquals(birthdate, user.getBirthdate());
        assertEquals(address, user.getAddress());
        assertEquals(phoneNumber, user.getPhoneNumber());
        assertEquals(email, user.getEmail());
        assertEquals(password, user.getPassword());
        assertEquals(baseSalary, user.getBaseSalary());
        assertEquals(role, user.getRole());

        // Test toBuilder
        User modifiedUser = user.toBuilder().firstName("Bob").build();
        assertEquals("Bob", modifiedUser.getFirstName());
        assertEquals(user.getLastName(), modifiedUser.getLastName());
        assertEquals(user.getId(), modifiedUser.getId());
    }
}