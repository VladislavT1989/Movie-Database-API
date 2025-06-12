package com.vladt.moviedatabaseapi.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vladt.moviedatabaseapi.dto.*;
import com.vladt.moviedatabaseapi.services.MovieService;

import jakarta.validation.Valid;
import lombok.*;

@AllArgsConstructor
//REST Controller that provides Endpoints for CRUD operations for movies
@RestController
@RequestMapping("/api/movies")
public class MovieController {
    private final MovieService movieService;

    //Create new movie
    @PostMapping
    public ResponseEntity<MovieSummaryDTO> createMovie(@Valid @RequestBody MovieCreateDTO request) {
        return new ResponseEntity<>(movieService.createMovie(request), HttpStatus.CREATED);
    }

    //Retrieve movie by ID
    @GetMapping("/{id}")
    public ResponseEntity<MovieSummaryDTO> getMovieById(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    @GetMapping
    public ResponseEntity<Page<MovieSummaryDTO>> getAllMovies(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "50") int size,
        @RequestParam(required = false) Long genre,
        @RequestParam(required = false) Long actor,
        @RequestParam(required = false) Integer releaseYear) {

    Pageable pageable = PageRequest.of(page, size);

    if (genre != null || actor != null || releaseYear != null) {
        List<MovieSummaryDTO> filteredMovies = movieService.searchMovies(null, genre, actor, releaseYear);
        return ResponseEntity.ok(
            new org.springframework.data.domain.PageImpl<>(filteredMovies, pageable, filteredMovies.size())
        );
    }

    return ResponseEntity.ok(movieService.getAllMovies(pageable));
}

    @GetMapping("/search")
     public ResponseEntity<List<MovieSummaryDTO>> searchMovies(@RequestParam(required = false) String title,
                                                              @RequestParam(required = false) Long genreId,
                                                              @RequestParam(required = false) Long actorId,
                                                              @RequestParam(required = false) Integer releaseYear
                                                              ) {
        return ResponseEntity.ok(movieService.searchMovies(title, genreId, actorId, releaseYear));
    }


    @GetMapping("/{id}/actors")
    public ResponseEntity<List<ActorDTO>> getActorsForMovie(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.getActorsByMovieId(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MovieSummaryDTO> updateMovie(@PathVariable Long id,
                                                      @Valid @RequestBody MovieUpdateDTO request) {
        return ResponseEntity.ok(movieService.updateMovie(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
            movieService.deleteMovie(id, force);
            return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats")
    public ResponseEntity<MovieStatsDTO> getMovieStatistics() {
        return ResponseEntity.ok(movieService.getMovieStatistics());
    }
}

