package com.vladt.moviedatabaseapi.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActorUpdateDTO {
    @NotBlank(message = "Actor name must not be blank")
    private String name;
    private LocalDate birthDate;
    private List<Long> movieIds; 
}
