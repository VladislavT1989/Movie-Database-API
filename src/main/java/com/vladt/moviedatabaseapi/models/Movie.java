package com.vladt.moviedatabaseapi.models;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

//The @Entity is there to tell Spring Data that particular class should be represented as a table in our relational database. 
@Entity
@Table(name = "movies")
// @AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //This is to avoid duplication of ID
    @Setter(AccessLevel.NONE) //This is so that ID cannot be changed from outside
    private Long id;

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

    @JsonManagedReference
    @ManyToMany
    @JoinTable(
        name = "movie_actors",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    private Set<Actor> actors = new HashSet<>();

    // === equals and hashCode based only on ID ===
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Movie)) return false;
        Movie movie = (Movie) o;
        return id != null && id.equals(movie.id);
    }

     @Override
    public int hashCode() {
        return 31;
    }

    //Helper Methods
    public void addGenre (Genre genre) {
        if (!this.genres.contains(genre)) {
            this.genres.add(genre);
            genre.addMovie(this);
        }
    }

    public void removeGenre (Genre genre) {
        if (this.genres.contains(genre)) {
            this.genres.remove(genre);
            genre.getMovies().remove(this);
    }
    }

    public void addActor(Actor actor) {
    if (!this.actors.contains(actor)) {
        this.actors.add(actor);
        if (!actor.getMovies().contains(this)) {
            actor.getMovies().add(this);
        }
    }
}

    public void removeActor(Actor actor) {
        if (this.actors.contains(actor)) {
            this.actors.remove(actor);
            actor.getMovies().remove(this);
        }
    }
}


