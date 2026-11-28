package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.klef.ms.sdp.entity.Show;
import com.klef.ms.sdp.repository.ShowRepository;

@DataJpaTest
@AutoConfigureTestDatabase(
    replace = AutoConfigureTestDatabase.Replace.NONE
)
public class ShowRepositoryTest {

    @Autowired
    private ShowRepository repository;

    @Test
    void testFindAllShows() {

        List<Show> shows = repository.findAll();

        assertNotNull(shows);
        assertFalse(shows.isEmpty());

        System.out.println("Total Shows: " + shows.size());
    }

    @Test
    void testFindShowById() {

        List<Show> shows = repository.findAll();

        assertFalse(shows.isEmpty());

        Long id = shows.get(0).getId();

        Optional<Show> show = repository.findById(id);

        assertTrue(show.isPresent());
        assertEquals(id, show.get().getId());

        System.out.println("Show ID: " + show.get().getId());
    }

    @Test
    void testFindShowByInvalidId() {

        Optional<Show> show = repository.findById(-1L);

        assertFalse(show.isPresent());

        System.out.println("Invalid Show ID Test Passed");
    }

    @Test
    void testDatabaseConnection() {

        long count = repository.count();

        assertTrue(count >= 0);

        System.out.println("Total Shows in Database: " + count);
    }

    @Test
    void testTotalShowCount() {

        long count = repository.count();

        assertEquals(count, repository.findAll().size());

        System.out.println("Show Count: " + count);
    }

    @Test
    void testShowDetails() {

        List<Show> shows = repository.findAll();

        assertFalse(shows.isEmpty());

        Show show = shows.get(0);

        assertNotNull(show);
        assertNotNull(show.getId());

        System.out.println("Show Details: " + show);
    }
}