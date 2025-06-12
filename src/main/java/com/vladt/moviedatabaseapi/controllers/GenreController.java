package com.vladt.moviedatabaseapi.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vladt.moviedatabaseapi.dto.GenreDTO;
import com.vladt.moviedatabaseapi.dto.GenreUpdateDTO;
import com.vladt.moviedatabaseapi.dto.MovieSummaryDTO;
import com.vladt.moviedatabaseapi.services.GenreService;

import jakarta.validation.Valid;

import lombok.*;

@AllArgsConstructor
//REST Controller that provides Endpoints for CRUD operations for genres
@RestController
@RequestMapping("/api/genres")
public class GenreController {
    private final GenreService genreService;

    @PostMapping
    public ResponseEntity<GenreDTO> createGenre(@Valid @RequestBody GenreDTO genreDTO) {
        return new ResponseEntity<>(genreService.createGenre(genreDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GenreDTO>> getAllGenres() {
        return ResponseEntity.ok(genreService.getAllGenres());
    }

    //Get a genre by ID
    @GetMapping("/{id}")
    public ResponseEntity<GenreDTO> getGenreById(@PathVariable Long id) {
        return ResponseEntity.ok(genreService.getGenreById(id));
    }
    

    //Get all movies in a specific genre
    @GetMapping("/{id}/movies")
    public ResponseEntity<List<MovieSummaryDTO>> getMoviesByGenreId(@PathVariable Long id) {
        return ResponseEntity.ok(genreService.getMoviesByGenreId(id));
    }

    //Update genre details by ID using PATCH
    @PatchMapping("/{id}") 
    public ResponseEntity<GenreDTO> updateGenre(@PathVariable Long id,
                                                @Valid @RequestBody GenreUpdateDTO genreUpdateDTO) {
        return ResponseEntity.ok(genreService.updateGenre(id, genreUpdateDTO.getName()));
    }
    //Delete genre by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable Long id, @RequestParam(required = false, defaultValue = "false") boolean force) { // Added @RequestParam
        genreService.deleteGenre(id, force); // Pass the force parameter to the service
        return ResponseEntity.noContent().build(); // 204 No Content on successful deletion
    }
}
