package com.vladt.moviedatabaseapi.controllers;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vladt.moviedatabaseapi.services.GenreService;

import jakarta.validation.Valid;

import com.vladt.moviedatabaseapi.models.Genre;
import com.vladt.moviedatabaseapi.models.Movie;

import lombok.*;

@AllArgsConstructor
//REST Controller that provides Endpoints for CRUD operations for genres
@RestController
@RequestMapping("/api/genres")
public class GenreController {
    private final GenreService genreService;

    // public GenreController(GenreService genreService) {
    //     this.genreService = genreService;
    // }

    @PostMapping
    public ResponseEntity<Genre> createGenre(@Valid @RequestBody Genre genre) {
        Genre createGenre = genreService.createGenre(genre);
        return new ResponseEntity<>(createGenre, HttpStatus.CREATED);
    }

    //Return list of genres
    @GetMapping
    public ResponseEntity<List<Genre>> getAllGenres() {
        List<Genre> genres = genreService.getAllGenres();
        return ResponseEntity.ok(genres);
    }

    //Get a genre by ID
    @GetMapping("/{id}")
    public ResponseEntity<Genre> getGenreById(@PathVariable Long id) {
        Genre genre = genreService.getGenreById(id);
        return ResponseEntity.ok(genre);
    }

    //Get all movies in a specific genre
    @GetMapping("/{id}/movies")
    public ResponseEntity<Set<Movie>> getMoviesByGenreId(@PathVariable Long id) {
        // EntityNotFoundException handled by @ControllerAdvice
        Set<Movie> movies = genreService.getMoviesByGenreId(id);
         // Note: Ensure Movie entity serialization doesn't cause issues (e.g., infinite recursion if it links back to Genre)
        return ResponseEntity.ok(movies);
    }

    //Update genre details by ID using PATCH
    @PatchMapping("/{id}") 
    public ResponseEntity<Genre> updateGenre(@PathVariable Long id, @RequestBody Map<String, Object> updates) {

        String newName = null;

        // Extract the name from the map if present and is a String
        if (updates.containsKey("name")) {
            Object nameValue = updates.get("name");
            if (nameValue instanceof String) {
                newName = (String) nameValue;
            } else if (nameValue != null) {
                 throw new IllegalArgumentException("Invalid format for 'name'. Expected a string.");
            }
        }


        if (newName != null && !StringUtils.hasText(newName)) {
             throw new IllegalArgumentException("Genre name cannot be blank if provided.");
        }

        // Check if the map is empty or doesn't contain the "name" key (or name is null),
    
         if (newName == null) {
             // Fetch the current genre to return it.
             Genre currentGenre = genreService.getGenreById(id);
             return ResponseEntity.ok(currentGenre); 
         }


        Genre updatedGenre = genreService.updateGenre(id, newName);

        // Return the updated genre with a 200 OK status
        return ResponseEntity.ok(updatedGenre);
    }

    //Delete genre by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable Long id, @RequestParam(required = false, defaultValue = "false") boolean force) { // Added @RequestParam
        genreService.deleteGenre(id, force); // Pass the force parameter to the service
        return ResponseEntity.noContent().build(); // 204 No Content on successful deletion
    }
}
