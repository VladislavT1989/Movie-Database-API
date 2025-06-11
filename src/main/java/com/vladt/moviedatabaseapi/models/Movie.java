package com.vladt.moviedatabaseapi.models;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

//The @Data provides us with embedded constructors and accessors so we can reduce the written code
@Data
//The @Entity is there to tell Spring Data that particular class should be represented as a table in our relational database. 
@Entity
@Table(name = "movies")
// @AllArgsConstructor
@RequiredArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //This is to avoid duplication of ID
    @Setter(AccessLevel.NONE) //This is so that ID cannot be changed from outside
    private Long id;

    @NotBlank(message = "Movie title cannot be blank")
    @Size(min = 1, max = 255, message = "Movie title must be between 1 and 255 characters")
    @Column(nullable = false)
    @NonNull private String title;

    @Min(value = 1878, message = "Release year must be after 1878")
    @Max(value = 2040, message = "Release year cannot be in the far future")
    @Column(name = "release_year")
    // private Long releaseYear;
    @NonNull private Integer releaseYear;

    @Min(value = 1, message = "Duration should be at least 1 minute long")
    @Max(value = 1000, message = "Duration cannot be longer than 1000 minutes")
    // private Long duration;
    @NonNull private Integer duration;

    @ManyToMany
    @JoinTable(
        name = "movie_genres",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "movie_actors",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    private Set<Actor> actors = new HashSet<>();
    
    // // Constructors
    // public Movie(String title, Integer releaseYear, Integer duration) {
    //     this.title = title;
    //     this.releaseYear = releaseYear;
    //     this.duration = duration;
    // }
    
    // // Getters and Setters
    // public Long getId() {
    //     return id;
    // }
    
    // public String getTitle() {
    //     return title;
    // }
    
    // public void setTitle(String title) {
    //     this.title = title;
    // }
    
    // public Integer getReleaseYear() {
    //     return releaseYear;
    // }
    
    // public void setReleaseYear(Integer releaseYear) {
    //     this.releaseYear = releaseYear;
    // }
    
    // public Integer getDuration() {
    //     return duration;
    // }
    
    // public void setDuration(Integer duration) {
    //     this.duration = duration;
    // }
    
    // public Set<Genre> getGenres() {
    //     return genres;
    // }
    
    // public void setGenres(Set<Genre> genres) {
    //     this.genres = genres;
    // }
    
    // public Set<Actor> getActors() {
    //     return actors;
    // }
    
    // public void setActors(Set<Actor> actors) {
    //     this.actors = actors;
    // }

    //Helper Methods
    public void addGenre (Genre genre) {
        this.genres.add(genre);
        genre.getMovies().add(this);
    }

    public void removeGenre (Genre genre) {
        this.genres.remove(genre);
        genre.getMovies().remove(this);
    }

    public void addActor (Actor actor) {
        this.actors.add(actor);
        actor.getMovies().add(this);
    }

    public void removeActor (Actor actor) {
        this.actors.remove(actor);
        actor.getMovies().remove(this);
    }
}


