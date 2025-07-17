package com.example.assetManagementReact;

import com.example.assetManagementReact.entity.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserEntityTest {

    @Test
    public void testUserFields() {
        User user = new User();
        user.setId(1L);
        user.setName("Aditi");
        user.setEmail("aditi@example.com");
        user.setPassword("password123");
        user.setRole("ADMIN");

        assertEquals(1L, user.getId());
        assertEquals("Aditi", user.getName());
        assertEquals("aditi@example.com", user.getEmail());
        assertEquals("password123", user.getPassword());
        assertEquals("ADMIN", user.getRole());
    }

    @Test
    public void testUserConstructor() {
        User user = new User(2L, "Sumit", "sumit@example.com", "1234", "EMPLOYEE");

        assertNotNull(user);
        assertEquals(2L, user.getId());
        assertEquals("Sumit", user.getName());
        assertEquals("sumit@example.com", user.getEmail());
        assertEquals("1234", user.getPassword());
        assertEquals("EMPLOYEE", user.getRole());
    }
}

