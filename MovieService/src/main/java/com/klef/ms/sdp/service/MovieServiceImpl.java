
package com.klef.ms.sdp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.MovieRequest;
import com.klef.ms.sdp.dto.MovieResponse;
import com.klef.ms.sdp.entity.Movie;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.MovieRepository;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository repository;

    public MovieServiceImpl(MovieRepository repository) {
        this.repository = repository;
    }

    @Override
    public MovieResponse saveMovie(MovieRequest request) {

        Movie movie = Movie.builder()
                .title(request.getTitle())
                .genre(request.getGenre())
                .language(request.getLanguage())
                .duration(request.getDuration())
                .description(request.getDescription())
                .build();

        Movie savedMovie = repository.save(movie);

        return mapToResponse(savedMovie);
    }

    @Override
    public List<MovieResponse> getAllMovies() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public MovieResponse getMovieById(Long id) {

        Movie movie = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Movie not found with id: " + id));

        return mapToResponse(movie);
    }

    @Override
    public MovieResponse updateMovie(Long id, MovieRequest request) {

        Movie movie = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Movie not found with id: " + id));

        movie.setTitle(request.getTitle());
        movie.setGenre(request.getGenre());
        movie.setLanguage(request.getLanguage());
        movie.setDuration(request.getDuration());
        movie.setDescription(request.getDescription());

        Movie updatedMovie = repository.save(movie);

        return mapToResponse(updatedMovie);
    }

    @Override
    public void deleteMovie(Long id) {

        Movie movie = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Movie not found with id: " + id));

        repository.delete(movie);
    }

    private MovieResponse mapToResponse(Movie movie) {

        return MovieResponse.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .genre(movie.getGenre())
                .language(movie.getLanguage())
                .duration(movie.getDuration())
                .description(movie.getDescription())
                .build();
    }
}
