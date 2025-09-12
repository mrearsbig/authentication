package com.mrearsbig.model.role;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void testNoArgsConstructorAndSettersAndGetters() {
        Role role = new Role();
        role.setId(1);
        role.setName("ADMIN");
        role.setDescription("Administrator role");

        assertEquals(1, role.getId());
        assertEquals("ADMIN", role.getName());
        assertEquals("Administrator role", role.getDescription());
    }

    @Test
    void testAllArgsConstructor() {
        Role role = new Role(2, "USER", "User role");
        assertEquals(2, role.getId());
        assertEquals("USER", role.getName());
        assertEquals("User role", role.getDescription());
    }

    @Test
    void testBuilder() {
        Role role = Role.builder()
                .id(3)
                .name("MANAGER")
                .description("Manager role")
                .build();

        assertEquals(3, role.getId());
        assertEquals("MANAGER", role.getName());
        assertEquals("Manager role", role.getDescription());
    }

    @Test
    void testToBuilder() {
        Role original = Role.builder()
                .id(4)
                .name("GUEST")
                .description("Guest role")
                .build();

        Role modified = original.toBuilder()
                .name("VISITOR")
                .build();

        assertEquals(4, modified.getId());
        assertEquals("VISITOR", modified.getName());
        assertEquals("Guest role", modified.getDescription());
    }
}