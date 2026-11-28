package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.klef.ms.sdp.entity.User;
import com.klef.ms.sdp.repository.UserRepository;
import com.klef.ms.sdp.service.UserService;

import java.util.List;
import java.util.Optional;

@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "spring.cloud.discovery.enabled=false",
        "spring.jpa.hibernate.ddl-auto=validate"
})
public class UserServiceIntegrationTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository repository;

    // Test 1: Service Injection
    @Test
    void testServiceInjection() {

        assertNotNull(userService);

        System.out.println("User Service Loaded Successfully");
    }

    // Test 2: Repository Injection
    @Test
    void testRepositoryInjection() {

        assertNotNull(repository);

        System.out.println("User Repository Loaded Successfully");
    }

    // Test 3: Get All Users
    @Test
    void testGetAllUsers() {

        List<User> users = repository.findAll();

        assertNotNull(users);
        assertFalse(users.isEmpty());

        System.out.println("Total Users: " + users.size());
    }

    // Test 4: Get User By ID
    @Test
    void testGetUserById() {

        List<User> users = repository.findAll();

        assertFalse(users.isEmpty());

        Long id = users.get(0).getId();

        Optional<User> user = repository.findById(id);

        assertTrue(user.isPresent());
        assertEquals(id, user.get().getId());

        System.out.println("User ID: " + id);
    }

    // Test 5: Invalid User ID
    @Test
    void testInvalidUserId() {

        Optional<User> user = repository.findById(-1L);

        assertFalse(user.isPresent());

        System.out.println("Invalid User ID Test Passed");
    }

    // Test 6: User Details
    @Test
    void testUserDetails() {

        List<User> users = repository.findAll();

        assertFalse(users.isEmpty());

        User user = users.get(0);

        assertNotNull(user.getId());
        assertNotNull(user.getEmail());

        System.out.println("User ID: " + user.getId());
        System.out.println("Email: " + user.getEmail());
    }

    // Test 7: User Count
    @Test
    void testUserCount() {

        long databaseCount = repository.count();

        long listCount = repository.findAll().size();

        assertEquals(databaseCount, listCount);

        System.out.println("Database Count: " + databaseCount);
        System.out.println("List Count: " + listCount);
    }
}