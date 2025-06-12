package com.vladt.moviedatabaseapi.dto;

import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieCreateDTO {
    @NotBlank(message = "Movie title cannot be blank")
    private String title;

    @NotNull(message = "Release year is mandatory")
    @Min(value = 1878, message = "Release year must be after 1878")
    @Max(value = 2040, message = "Release year cannot be in the far future")
    private Integer releaseYear;

    @NotNull(message = "Duration is mandatory")
    @Min(value = 1, message = "Duration must be at least 1 minute long")
    private Integer duration;
    private List<Long> actorIds;
    private List<Long> genreIds;

    public Object getActorIds;

    public Object getGenreIds;
}
