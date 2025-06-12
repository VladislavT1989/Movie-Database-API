package com.vladt.moviedatabaseapi.dto;

import java.util.List;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieSummaryDTO {
    private Long id;
    private String title;
    private Integer releaseYear;
    private Integer duration;
    private List<String> actorNames;
    private List<String> genreNames;
    
}
