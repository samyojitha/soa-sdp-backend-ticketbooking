package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.dto.ShowRequest;
import com.klef.ms.sdp.dto.ShowResponse;

public interface ShowService 
{
    ShowResponse saveShow(ShowRequest request);

    List<ShowResponse> getAllShows();

    ShowResponse getShowById(Long id);

    ShowResponse updateShow(Long id, ShowRequest request);

    void deleteShow(Long id);
}