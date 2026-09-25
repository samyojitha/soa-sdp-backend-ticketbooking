package com.klef.ms.sdp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShowResponse {

    private Long showId;
    private String movieName;
    private String theatreName;
    private String showDate;
    private String showTime;
}