package com.vladt.moviedatabaseapi.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
// import lombok.*;

// @AllArgsConstructor
public class ActorDTO {
    private Long id;

    @NotNull(message = "Actor name cannot be empty")    
    @Size(min = 2, max = 100, message = "Actor name must be between 2 and 100 characters long")
    private String name;

    @Past(message = "Birth date must be in the past")
    private LocalDate birthDate;

    // Constructors
    public ActorDTO(Long id, String name, LocalDate birthDate) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
