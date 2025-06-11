package com.vladt.moviedatabaseapi.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vladt.moviedatabaseapi.dto.ActorDTO;
import com.vladt.moviedatabaseapi.dto.MovieCreateDTO;
import com.vladt.moviedatabaseapi.dto.MovieSummaryDTO;
import com.vladt.moviedatabaseapi.dto.MovieUpdateDTO;
import com.vladt.moviedatabaseapi.services.MovieService;

import jakarta.validation.Valid;
import lombok.*;

@AllArgsConstructor
//REST Controller that provides Endpoints for CRUD operations for movies
@RestController
@RequestMapping("/api/movies")
public class MovieController {
    private final MovieService movieService;

    // // Constructor dependency injection
    // public MovieController(MovieService movieService) {
    //     this.movieService = movieService;
    // }

    //Create new movie
    @PostMapping
    public ResponseEntity<MovieSummaryDTO> createMovie(@Valid @RequestBody MovieCreateDTO request) {
        MovieSummaryDTO movie = movieService.createMovie(request);
        return new ResponseEntity<>(movie, HttpStatus.CREATED);
    }

    //Retrieve movie by ID
    @GetMapping("/{id}")
    public ResponseEntity<MovieSummaryDTO> getMovieById(@PathVariable Long id) {
        MovieSummaryDTO movie = movieService.getMovieById(id);
        return ResponseEntity.ok(movie);
    }

    //Retrieve movies with pagination
    @GetMapping
    public ResponseEntity<Page<MovieSummaryDTO>> getAllMoviesWithPagination(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "25") int size,
        @RequestParam(value = "genre", required = false) Long genreId,
        @RequestParam(value = "actor", required = false) Long actorId,
        @RequestParam(value = "year", required = false) Integer releaseYear) {
            Pageable pageable = PageRequest.of(page, size);
            Page<MovieSummaryDTO> movies;
        
            //Return filtered results without pagination
            if (genreId != null) {
                List<MovieSummaryDTO> filteredMovies = movieService.getMoviesByGenre(genreId);
                return ResponseEntity.ok(new PageImpl<>(filteredMovies, pageable, filteredMovies.size()));
            } else if (actorId != null) {
                List<MovieSummaryDTO> filteredMovies = movieService.getMoviesByActor(actorId);
                return ResponseEntity.ok(new PageImpl<>(filteredMovies, pageable, filteredMovies.size()));
            } else if (releaseYear != null){
                List<MovieSummaryDTO> filteredMovies = movieService.getMoviesByReleaseYear(releaseYear);
                return ResponseEntity.ok(new PageImpl<>(filteredMovies, pageable, filteredMovies.size()));
            } else {
                //No filters
                movies = movieService.getAllMovies(pageable);
                return ResponseEntity.ok(movies);
            }
        }

        @GetMapping("/search")
        public ResponseEntity<List<MovieSummaryDTO>> searchMovies(
            @RequestParam String title,
            @RequestParam(required = false) Integer releaseYear) {
                List<MovieSummaryDTO> results;

                if(releaseYear != null) {
                    results = movieService.getMoviesByTitleAndYear(title, releaseYear);
                } else {
                    results = movieService.getMoviesByTitle(title);
                }
            return ResponseEntity.ok(results);
        }

        @GetMapping("/{id}/actors")
            public ResponseEntity<List<ActorDTO>> getActorsForMovie(@PathVariable Long id) {
                List<ActorDTO> actors = movieService.getActorsByMovieId(id);
                return ResponseEntity.ok(actors);
        }

        @PatchMapping("/{id}")
        public ResponseEntity<MovieSummaryDTO> updateMovie(@PathVariable Long id, @Valid @RequestBody MovieUpdateDTO request) {
            MovieSummaryDTO updatedMovie = movieService.updateMovie(id, request);
            return ResponseEntity.ok(updatedMovie);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteMovie(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
            movieService.deleteMovie(id, force);
            return ResponseEntity.noContent().build();
        }

        @GetMapping("/stats")
        public ResponseEntity<Map<String, Long>> getMovieStatistics() {
            Map<String, Long> stats = new HashMap<>();
            stats.put("totalMovies", movieService.getMovieCount());
            stats.put("totalGenres", movieService.getGenreCount());
            stats.put("totalActors", movieService.getActorCount());
            return ResponseEntity.ok(stats);
        }
}

