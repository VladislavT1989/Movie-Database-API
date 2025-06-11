package com.vladt.moviedatabaseapi.models;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.*;

//The @Data provides us with embedded constructors and accessors so we can reduce the written code
@Data
//The @Entity is there to tell Spring Data that particular class should be represented as a table in our relational database. 
@Entity
@Table(name = "actors")
// @NoArgsConstructor
// @AllArgsConstructor
public class Actor {
    @Id
    //This is to avoid duplication of ID
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @Size(min = 2, max = 100, message = "Name of the actor must be between 2 and 100 characters long")
    @Column(nullable = false)
    private String name;

    @Past(message = "Birth date must be in the past")
    @JsonFormat(pattern = "yyyy-MM-dd", shape = JsonFormat.Shape.STRING)
    @Column(name = "birth_date")
    //private Long birthDate;
    private LocalDate birthDate;

    @JsonIgnore
    @ManyToMany(mappedBy = "actors")
    private Set<Movie> movies = new HashSet<>();

    //Constructors
    public Actor(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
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
    
    public LocalDate getBirthDate() {
        return birthDate;
    }
    
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
    
    public Set<Movie> getMovies() {
        return movies;
    }
    
    public void setMovies(Set<Movie> movies) {
        this.movies = movies;
    }

    //Helper Methods
    public void addMovie (Movie movie) {
        this.movies.add(movie);
        movie.getActors().add(this);
    }

    public void removeMovie (Movie movie) {
        this.movies.remove(movie);
        movie.getActors().remove(this);
    }
}
