
package com.klef.ms.sdp.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MovieService")
public interface MovieClient {

    @GetMapping("/movie/")
    String home();

    @GetMapping("/movie/displayall")
    List<Map<String, Object>> getAllMovies();

    @GetMapping("/movie/display/{id}")
    Map<String, Object> getMovieById(
        @PathVariable("id") Long id);
}
