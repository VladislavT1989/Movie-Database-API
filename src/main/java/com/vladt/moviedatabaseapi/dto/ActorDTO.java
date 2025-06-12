package com.vladt.moviedatabaseapi.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActorDTO {
    private Long id;

    @NotNull(message = "Actor name cannot be empty")    
    @Size(min = 2, max = 100, message = "Actor name must be between 2 and 100 characters long")
    private String name;

    @Past(message = "Birth date must be in the past")
    private LocalDate birthDate;
}
