package com.vladt.moviedatabaseapi.dto;

import java.util.List;

import jakarta.validation.constraints.Min;
// import lombok.*;

// @AllArgsConstructor
public class MovieUpdateDTO {
    private String title;

    @Min(value = 1878, message = "Release year must be after 1878")
    private Integer releaseYear;

    @Min(value = 1, message = "Duration must be at least 1 minute long")
    private Integer duration;

    private List<Long> actorIds;
    private List<Long> genreIds;

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public List<Long> getActorIds() {
        return actorIds;
    }

    public void setActorIds(List<Long> actorIds) {
        this.actorIds = actorIds;
    }

    public List<Long> getGenreIds() {
        return genreIds;
    }

    public void setGenreIds(List<Long> genreIds) {
        this.genreIds = genreIds;
    }
}
