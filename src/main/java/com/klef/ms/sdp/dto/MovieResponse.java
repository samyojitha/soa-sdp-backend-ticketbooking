package com.klef.ms.sdp.dto;



import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MovieResponse 
{
    private Long id;
    private String title;
    private String genre;
    private String language;
    private Integer duration;
    private String description;
}