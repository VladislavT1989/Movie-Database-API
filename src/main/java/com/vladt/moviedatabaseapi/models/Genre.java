package com.vladt.moviedatabaseapi.models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.*;

//The @Entity is there to tell Spring Data that particular class should be represented as a table in our relational database. 
@Entity
@Table(name = "genres")
@Getter
@Setter
@AllArgsConstructor

public class Genre {
    @Id
    //This is to avoid duplication of ID
    @GeneratedValue(strategy = GenerationType.IDENTITY) //This is to avoid duplication of ID
    @Setter(AccessLevel.NONE) //This is so that ID cannot be changed from outside
    private Long id;

    @NotBlank(message = "Genre name cannot be blank")
    @Size(min = 2, max = 50, message = "Genre name must be between 2 and 50 characters")
    @Column(nullable = false, unique = true)
    private String name;

    @JsonIgnore
    @ManyToMany(mappedBy = "genres")
    private Set<Movie> movies = new HashSet<>();

    // === equals and hashCode based only on ID ===
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Genre)) return false;
        Genre genre = (Genre) o;
        return id != null && id.equals(genre.id);
    }

     @Override
    public int hashCode() {
        //return 31;
        return id != null ? id.hashCode() : 0;
    }
    // Constructors
    public Genre() {
    }
    
    public Genre(String name) {
        this.name = name;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Set<Movie> getMovies() {
        return movies;
    }
    
    public void setMovies(Set<Movie> movies) {
        this.movies = movies;
    }
    
    //Helper Methods
    public void addMovie (Movie movie) {
        if(!this.movies.contains(movie)) {
            this.movies.add(movie);
            if (!movie.getGenres().contains(this)) {
            movie.getGenres().add(this);
        }
        }
    }

    public void removeMovie (Movie movie) {
       if (this.movies.contains(movie)) {
            this.movies.remove(movie);
            movie.getGenres().remove(this);
        }
    }
}
