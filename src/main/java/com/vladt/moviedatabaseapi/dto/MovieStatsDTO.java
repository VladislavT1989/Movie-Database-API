package com.vladt.moviedatabaseapi.dto;

import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieStatsDTO {
    private long totalMovies;
    private long totalGenres;
    private long totalActors;
}
