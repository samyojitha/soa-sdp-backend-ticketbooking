package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.klef.ms.sdp.entity.User;
import com.klef.ms.sdp.repository.UserRepository;

@DataJpaTest
@AutoConfigureTestDatabase(
    replace = AutoConfigureTestDatabase.Replace.NONE
)
public class UserRepositoryTest {

    @Autowired
    private UserRepository repository;

    @Test
    void testFindAllUsers() {

        List<User> users = repository.findAll();

        assertNotNull(users);
        assertFalse(users.isEmpty());

        System.out.println("Total Users: " + users.size());
    }

    @Test
    void testFindUserById() {

        List<User> users = repository.findAll();

        assertFalse(users.isEmpty());

        Long id = users.get(0).getId();

        Optional<User> user = repository.findById(id);

        assertTrue(user.isPresent());
        assertEquals(id, user.get().getId());

        System.out.println("User ID: " + user.get().getId());
    }

    @Test
    void testFindUserByInvalidId() {

        Optional<User> user = repository.findById(-1L);

        assertFalse(user.isPresent());

        System.out.println("Invalid User ID Test Passed");
    }

    @Test
    void testDatabaseConnection() {

        long count = repository.count();

        assertTrue(count >= 0);

        System.out.println("Total Users in Database: " + count);
    }

    @Test
    void testTotalUserCount() {

        long count = repository.count();

        assertEquals(count, repository.findAll().size());

        System.out.println("User Count: " + count);
    }

    @Test
    void testUserDetails() {

        List<User> users = repository.findAll();

        assertFalse(users.isEmpty());

        User user = users.get(0);

        assertNotNull(user.getId());
        assertNotNull(user.getName());
        assertNotNull(user.getEmail());

        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
    }

    @Test
    void testUserEmail() {

        List<User> users = repository.findAll();

        assertFalse(users.isEmpty());

        User user = users.get(0);

        assertNotNull(user.getEmail());
        assertFalse(user.getEmail().isBlank());

        System.out.println("Email: " + user.getEmail());
    }
}