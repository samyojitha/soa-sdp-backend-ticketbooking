package com.klef.ms.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.ShowRequest;
import com.klef.ms.sdp.dto.ShowResponse;
import com.klef.ms.sdp.entity.Show;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.ShowRepository;

@Service
public class ShowServiceImpl implements ShowService 
{
    @Autowired
    private ShowRepository repository;

    @Override
    public ShowResponse saveShow(ShowRequest request) 
    {
        Show show = Show.builder()
                .movieId(request.getMovieId())
                .theatreName(request.getTheatreName())
                .screenName(request.getScreenName())
                .showDate(request.getShowDate())
                .showTime(request.getShowTime())
                .totalSeats(request.getTotalSeats())
                .availableSeats(request.getAvailableSeats())
                .build();

        Show savedShow = repository.save(show);

        return mapToResponse(savedShow);
    }

    @Override
    public List<ShowResponse> getAllShows() 
    {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ShowResponse getShowById(Long id) 
    {
        Show show = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Show not found with id : " + id));

        return mapToResponse(show);
    }

    @Override
    public ShowResponse updateShow(Long id, ShowRequest request) 
    {
        Show show = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Show not found with id : " + id));

        show.setMovieId(request.getMovieId());
        show.setTheatreName(request.getTheatreName());
        show.setScreenName(request.getScreenName());
        show.setShowDate(request.getShowDate());
        show.setShowTime(request.getShowTime());
        show.setTotalSeats(request.getTotalSeats());
        show.setAvailableSeats(request.getAvailableSeats());

        Show updatedShow = repository.save(show);

        return mapToResponse(updatedShow);
    }

    @Override
    public void deleteShow(Long id) 
    {
        Show show = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Show not found with id : " + id));

        repository.delete(show);
    }

    private ShowResponse mapToResponse(Show show) 
    {
        return ShowResponse.builder()
                .id(show.getId())
                .movieId(show.getMovieId())
                .theatreName(show.getTheatreName())
                .screenName(show.getScreenName())
                .showDate(show.getShowDate())
                .showTime(show.getShowTime())
                .totalSeats(show.getTotalSeats())
                .availableSeats(show.getAvailableSeats())
                .build();
    }
}