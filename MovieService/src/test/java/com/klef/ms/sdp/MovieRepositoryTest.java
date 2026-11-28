package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.klef.ms.sdp.entity.Movie;
import com.klef.ms.sdp.repository.MovieRepository;

@DataJpaTest
@AutoConfigureTestDatabase(
    replace = AutoConfigureTestDatabase.Replace.NONE
)
public class MovieRepositoryTest {

    @Autowired
    private MovieRepository repository;

    @Test
    void testFindAllMovies() {

        List<Movie> movies = repository.findAll();

        assertNotNull(movies);
        assertFalse(movies.isEmpty());

        System.out.println("Total Movies: " + movies.size());
    }

    @Test
    void testFindMovieById() {

        List<Movie> movies = repository.findAll();
        assertFalse(movies.isEmpty());

        Long id = movies.get(0).getId();

        Optional<Movie> movie = repository.findById(id);

        assertTrue(movie.isPresent());
        assertEquals(id, movie.get().getId());

        System.out.println("Movie ID: " + movie.get().getId());
        System.out.println("Title: " + movie.get().getTitle());
    }

    @Test
    void testFindMovieByInvalidId() {

        Optional<Movie> movie = repository.findById(-1L);

        assertFalse(movie.isPresent());

        System.out.println("Invalid Movie ID Test Passed");
    }

    @Test
    void testDatabaseConnection() {

        long count = repository.count();

        assertTrue(count >= 0);

        System.out.println("Total Movies in Database: " + count);
    }

    @Test
    void testMovieDetails() {

        List<Movie> movies = repository.findAll();
        assertFalse(movies.isEmpty());

        Movie movie = movies.get(0);

        assertNotNull(movie.getTitle());
        assertNotNull(movie.getGenre());
        assertNotNull(movie.getLanguage());
        assertNotNull(movie.getDescription());

        System.out.println("Title: " + movie.getTitle());
        System.out.println("Genre: " + movie.getGenre());
        System.out.println("Language: " + movie.getLanguage());
        System.out.println("Duration: " + movie.getDuration());
        System.out.println("Description: " + movie.getDescription());
    }

    @Test
    void testTotalMovieCount() {

        long count = repository.count();

        assertEquals(count, repository.findAll().size());

        System.out.println("Movie Count: " + count);
    }

    @Test
    void testMovieTitle() {

        List<Movie> movies = repository.findAll();
        assertFalse(movies.isEmpty());

        Movie movie = movies.get(0);

        assertNotNull(movie.getTitle());
        assertFalse(movie.getTitle().isBlank());

        System.out.println("Movie Title: " + movie.getTitle());
    }
}