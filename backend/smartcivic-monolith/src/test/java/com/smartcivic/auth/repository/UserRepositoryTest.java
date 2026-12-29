package com.smartcivic.auth.repository;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.smartcivic.auth.entity.Role;
import com.smartcivic.auth.entity.User;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private EntityManager entityManager;

    @Test
    void testUserRepository() {

        String email = UUID.randomUUID() + "@example.invalid";

        assertFalse(userRepository.existsByEmail(email));

        assertTrue(userRepository.findByEmail(email).isEmpty());
        
        
        
    }
    
    @Test
    @Transactional
    void shouldSaveAndFindUserByEmail() {

        // Step 1: Generate a unique email
        String email = UUID.randomUUID() + "@example.invalid";

        // Step 2: Create a temporary user
        User user = new User();

        user.setFullName("Test Citizen");
        user.setEmail(email);
        user.setPasswordHash("TEST_ONLY_PLACEHOLDER");
        user.setRole(Role.CITIZEN);
        user.setActive(true);

        // Step 3: Save the user
        User savedUser = userRepository.saveAndFlush(user);

        // Step 4: Verify generated primary key
        assertNotNull(savedUser.getUserId());

        // Step 5: Clear managed entities
        entityManager.clear();

        // Step 6: Check whether the email exists
        assertTrue(userRepository.existsByEmail(email));

        // Step 7: Retrieve the user
        User fetchedUser = userRepository.findByEmail(email)
                .orElseThrow();

        // Step 8: Verify user details
        assertEquals(savedUser.getUserId(), fetchedUser.getUserId());
        assertEquals(email, fetchedUser.getEmail());
        assertEquals("Test Citizen", fetchedUser.getFullName());
        assertEquals(Role.CITIZEN, fetchedUser.getRole());
    }
    
}
