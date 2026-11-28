package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.klef.ms.sdp.dto.MovieResponse;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.MovieRepository;
import com.klef.ms.sdp.service.MovieService;

@SpringBootTest(properties = {
    "eureka.client.enabled=false",
    "spring.cloud.discovery.enabled=false",
    "spring.jpa.hibernate.ddl-auto=validate"
})
@Transactional
public class MovieServiceIntegrationTest {

    @Autowired
    private MovieService movieService;

    @Autowired
    private MovieRepository repository;

    // Test 1: Service Injection
    @Test
    void testServiceInjection() {

        assertNotNull(movieService);

        System.out.println("Movie Service Loaded Successfully");
    }

    // Test 2: Get All Movies
    @Test
    void testGetAllMovies() {

        List<MovieResponse> movies =
                movieService.getAllMovies();

        assertNotNull(movies);
        assertFalse(movies.isEmpty());

        System.out.println("Total Movies: " + movies.size());
    }

    // Test 3: Get Movie By ID
    @Test
    void testGetMovieById() {

        List<MovieResponse> movies =
                movieService.getAllMovies();

        assertFalse(movies.isEmpty());

        Long id = movies.get(0).getId();

        MovieResponse movie =
                movieService.getMovieById(id);

        assertNotNull(movie);
        assertEquals(id, movie.getId());

        System.out.println("Movie ID: " + movie.getId());
        System.out.println("Title: " + movie.getTitle());
    }

    // Test 4: Invalid Movie ID
    @Test
    void testInvalidMovieId() {

        assertThrows(
                ResourceNotFoundException.class,
                () -> movieService.getMovieById(-1L)
        );

        System.out.println("Invalid Movie ID Test Passed");
    }

    // Test 5: Movie Details
    @Test
    void testMovieDetails() {

        List<MovieResponse> movies =
                movieService.getAllMovies();

        assertFalse(movies.isEmpty());

        MovieResponse movie = movies.get(0);

        assertNotNull(movie.getTitle());
        assertNotNull(movie.getGenre());
        assertNotNull(movie.getLanguage());
        assertNotNull(movie.getDescription());

        System.out.println("Title: " + movie.getTitle());
        System.out.println("Genre: " + movie.getGenre());
        System.out.println("Language: " + movie.getLanguage());
        System.out.println("Duration: " + movie.getDuration());
    }

    // Test 6: Service and Repository Integration
    @Test
    void testMovieCount() {

        long databaseCount = repository.count();

        int serviceCount =
                movieService.getAllMovies().size();

        assertEquals(databaseCount, serviceCount);

        System.out.println("Database Count: " + databaseCount);
        System.out.println("Service Count: " + serviceCount);
    }

    // Test 7: Delete Invalid Movie
    @Test
    void testDeleteInvalidMovie() {

        assertThrows(
                ResourceNotFoundException.class,
                () -> movieService.deleteMovie(-1L)
        );

        System.out.println("Invalid Movie Deletion Test Passed");
    }
}
