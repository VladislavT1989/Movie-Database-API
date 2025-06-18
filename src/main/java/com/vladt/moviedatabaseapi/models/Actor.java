package com.vladt.moviedatabaseapi.models;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

//The @Entity is there to tell Spring Data that particular class should be represented as a table in our relational database. 
@Entity
@Table(name = "actors")
@NoArgsConstructor
@AllArgsConstructor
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
    @Column(name = "birthdate")
    private LocalDate birthDate;

    @JsonBackReference
    @ManyToMany(mappedBy = "actors")
    private Set<Movie> movies = new HashSet<>();

    // === equals and hashCode based only on ID ===
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Actor)) return false;
        Actor actor = (Actor) o;
        return id != null && id.equals(actor.id);
    }

     @Override
    public int hashCode() {
        //return 31;
        return id != null ? id.hashCode() : 0;
    }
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
        if (!this.movies.contains(movie)) {
            this.movies.add(movie);
        if (!movie.getActors().contains(this)) {
            movie.getActors().add(this);
        }
    }
    }

    public void removeMovie (Movie movie) {
        if(this.movies.contains(movie)) {
            this.movies.remove(movie);
            movie.getActors().remove(this);
        }
    }
}
