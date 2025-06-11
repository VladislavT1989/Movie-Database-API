package com.vladt.moviedatabaseapi.dto;

import java.util.List;

// import lombok.*;

// @AllArgsConstructor
public class MovieSummaryDTO {
    private Long id;
    private String title;
    private Integer releaseYear;
    private Integer duration;
    private List<String> actorNames;
    private List<String> genreNames;
    
    // Constructor 
    public MovieSummaryDTO(Long id, String title, Integer releaseYear, Integer duration, 
                          List<String> actorNames, List<String> genreNames) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.duration = duration;
        this.actorNames = actorNames;
        this.genreNames = genreNames;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public List<String> getActorNames() {
        return actorNames;
    }
    
    public void setActorNames(List<String> actorNames) {
        this.actorNames = actorNames;
    }
    
    public List<String> getGenreNames() {
        return genreNames;
    }
    
    public void setGenreNames(List<String> genreNames) {
        this.genreNames = genreNames;
    }
}
