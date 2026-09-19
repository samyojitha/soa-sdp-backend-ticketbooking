package com.klef.ms.sdp.service;



import java.util.List;

import com.klef.ms.sdp.dto.MovieRequest;
import com.klef.ms.sdp.dto.MovieResponse;

public interface MovieService 
{
    MovieResponse saveMovie(MovieRequest request);

    List<MovieResponse> getAllMovies();

    MovieResponse getMovieById(Long id);

    MovieResponse updateMovie(Long id, MovieRequest request);

    void deleteMovie(Long id);
}
