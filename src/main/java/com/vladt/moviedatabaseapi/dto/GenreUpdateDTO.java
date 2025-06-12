package com.vladt.moviedatabaseapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GenreUpdateDTO {
    @NotBlank(message = "Genre name must not be blank")
    private String name;
}
