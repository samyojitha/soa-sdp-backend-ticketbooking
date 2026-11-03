
package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.MovieRequest;
import com.klef.ms.sdp.dto.MovieResponse;
import com.klef.ms.sdp.service.MovieService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/movie")
public class MovieController {

    private final MovieService service;

    @Value("${server.port}")
    private String port;


    public MovieController(MovieService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "Movie Service Project";
    }

    @GetMapping("/instance")
    public String instance() {
        return "Movie Service instance running on port: " + port;
    }

    @PostMapping("/add")
    public ResponseEntity<MovieResponse> saveMovie(
            @Valid @RequestBody MovieRequest request) {

        return new ResponseEntity<>(
                service.saveMovie(request),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<MovieResponse>> getAllMovies() {

        System.out.println("Movie Service instance running on port: " + port);

        return ResponseEntity.ok(service.getAllMovies());
    }


    @GetMapping("/display/{id}")
    public ResponseEntity<MovieResponse> getMovieById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getMovieById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<MovieResponse> updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody MovieRequest request) {

        return ResponseEntity.ok(service.updateMovie(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMovie(
            @PathVariable Long id) {

        service.deleteMovie(id);

        return ResponseEntity.ok("Movie deleted successfully.");
    }
}
