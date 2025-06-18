package com.vladt.moviedatabaseapi.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GenreDTO {
    private Long id;

    @NotBlank(message = "Genre name must not be blank")
    @Size(min = 2, max = 50, message = "Genre name must be between 2 and 50 characters")
    private String name;
}
