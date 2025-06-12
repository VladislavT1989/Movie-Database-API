package com.vladt.moviedatabaseapi.services;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.List;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.vladt.moviedatabaseapi.exceptions.ResourceNotFoundException;
import com.vladt.moviedatabaseapi.exceptions.MovieDuplicatedException;
import com.vladt.moviedatabaseapi.models.*;
import com.vladt.moviedatabaseapi.repositories.*;
import com.vladt.moviedatabaseapi.dto.*;


import org.springframework.transaction.annotation.Transactional;

import lombok.*;

@AllArgsConstructor
@Service
public class MovieService {
    private final ActorRepository actorRepository;
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;

    //Constructor Dependency Injection generated via AllArgsConstructor

    //DTO Mapping Method
    private MovieSummaryDTO mapMovieToDto (Movie movie) {
        List<String> actorNames = movie.getActors()
                                        .stream()
                                        .map (Actor::getName)
                                        .collect(Collectors.toList());
        
        List<String> genreNames = movie.getGenres()
                                        .stream()
                                        .map(Genre::getName)
                                        .collect(Collectors.toList());

        return new MovieSummaryDTO(movie.getId(),
                                    movie.getTitle(),
                                    movie.getReleaseYear(),
                                    movie.getDuration(),
                                    actorNames,
                                    genreNames
                                    );
    }

    private ActorDTO mapActorToDto(Actor actor) {
        return new ActorDTO(actor.getId(), actor.getName(), actor.getBirthDate());
    }

    @Transactional
    public MovieSummaryDTO createMovie(MovieCreateDTO request) {
        List<Movie> existingMovies = movieRepository.findByTitleIgnoreCaseAndReleaseYear(request
                                                                        .getTitle(),
                                                                        request.getReleaseYear());

        if (!existingMovies.isEmpty()) {
            throw new MovieDuplicatedException("Movie with the same title and release year already exists.");
        }

        //Creating base Movie object
         Movie movie = new Movie(
            request.getTitle(), 
            request.getReleaseYear(), 
            request.getDuration());
        
        //Attach actors
        if (request.getActorIds() != null && !request.getActorIds().isEmpty()) {
            Set<Actor> actors = request.getActorIds().stream()
                                        .map(id -> actorRepository.findById(id)
                                        .orElseThrow(() -> new ResourceNotFoundException("Actor not found with ID: " + id)))
                                        .collect(Collectors.toSet());
            actors.forEach(movie::addActor);
        }

        //Attach a Genre
        if (request.getGenreIds() != null && !request.getGenreIds().isEmpty()) {
            Set<Genre> genres = request.getGenreIds().stream()
                                                    .map(id -> genreRepository.findById(id)
                                                    .orElseThrow(() -> new ResourceNotFoundException("Genre not found with ID: " + id)))
                                                    .collect(Collectors.toSet());
            genres.forEach(movie::addGenre);
        }

        //Save and return DTO
        Movie savedMovie = movieRepository.save(movie);
        return mapMovieToDto(savedMovie);
    }

    @Transactional(readOnly = true)
    public MovieSummaryDTO getMovieById(Long id) {
        Movie movie = movieRepository.findById(id)
                                        .orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + id));
        return mapMovieToDto(movie);
    }

    @Transactional(readOnly = true)
    public Page<MovieSummaryDTO> getAllMovies(Pageable pageable) {
        // If Pageable.unpaged() is passed, it means no pagination is requested.
        // In this case, call findAll() without a Pageable parameter to get all results as a single Page.
        if (pageable.isUnpaged()) {
            List<Movie> allMovies = movieRepository.findAll(); //This calls the non-paginated findAll()
            return new PageImpl<>(allMovies.stream()
                                            .map(this::mapMovieToDto)
                                            .collect(Collectors.toList()));
        } else {
            // Otherwise, use the provided pageable for pagination
            Page<Movie> movies = movieRepository.findAll(pageable);
            return movies.map(this::mapMovieToDto);
        }
    }
    @Transactional(readOnly = true)
    public List<MovieSummaryDTO> getMoviesByTitle(String title) {
        List<Movie> movies = movieRepository.findByTitleContainingIgnoreCase(title);
        return movies.stream()
                        .map(this::mapMovieToDto)
                        .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<MovieSummaryDTO> getMoviesByTitleAndYear(String title, Integer releaseYear) {
        // return movieRepository.findByTitleIgnoreCaseAndReleaseYear(title, releaseYear)
        //                         .map(this::mapMovieToDto);
        List<Movie> movies = movieRepository.findByTitleIgnoreCaseAndReleaseYear(title, releaseYear);
        return movies.stream()
                        .map(this::mapMovieToDto)
                        .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MovieSummaryDTO> getMoviesByReleaseYear(Integer releaseYear) {
        List<Movie> movies = movieRepository.findByReleaseYear(releaseYear);
        return movies.stream()
                        .map(this::mapMovieToDto)
                        .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MovieSummaryDTO> getMoviesByActor(Long actorId) {
        // Check if the actor exists
        actorRepository.findById(actorId)
                        .orElseThrow(() -> new ResourceNotFoundException("Actor", "ID", actorId));
        List<Movie> movies = movieRepository.findByActorId(actorId); //
        return movies.stream()
                        .map(this::mapMovieToDto)
                        .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MovieSummaryDTO> getMoviesByGenre(Long genreId) {
        // Check if the genre exists
        genreRepository.findById(genreId)
                        .orElseThrow(() -> new ResourceNotFoundException("Genre", "ID", genreId));
        List<Movie> movies = movieRepository.findByGenreId(genreId); //
        return movies.stream()
                        .map(this::mapMovieToDto)
                        .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ActorDTO> getActorsByMovieId(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                                        .orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + movieId));

        return movie.getActors()
                    .stream()
                    .map(this::mapActorToDto) 
                    .collect(Collectors.toList());
    }

    @Transactional
    public MovieSummaryDTO updateMovie(Long id, MovieUpdateDTO request) {
        Movie movie = movieRepository.findById(id)
                                        .orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + id));

        if (request.getTitle() != null) {
            movie.setTitle(request.getTitle());
        }

        if (request.getReleaseYear() != null) {
            movie.setReleaseYear(request.getReleaseYear());
        }

        if (request.getDuration() != null) {
            movie.setDuration(request.getDuration());
        }

        //Update relationships for actors
        if (request.getActorIds() != null) {
            Set<Actor> currentActors = new HashSet<>(movie.getActors());
            Set<Actor> newActors = request.getActorIds()
                                            .stream()  
                                            .map(actorId -> actorRepository.findById(actorId)
                                            .orElseThrow(() -> new ResourceNotFoundException("Actor not found with ID: " + actorId)))
                                            .collect(Collectors.toSet());

            //Remove actors that are no longer associated
            currentActors.stream()
                            .filter(actor -> !newActors.contains(actor))
                            .forEach(movie::removeActor);

            //Add a new actor
            newActors.stream()
                        .filter(actor -> !currentActors.contains(actor))
                        .forEach(movie::addActor);
        }

        //Update genre relationships
        if (request.getGenreIds() != null) {
            Set<Genre> currentGenres = new java.util.HashSet<>(movie.getGenres());
            Set<Genre> newGenres = request.getGenreIds()
                                            .stream()
                                            .map(genreId -> genreRepository.findById(genreId)
                                            .orElseThrow(() -> new ResourceNotFoundException("Genre not found with ID: " + genreId)))
                                            .collect(Collectors.toSet());

            // Remove genres that are no longer associated
            currentGenres.stream()
                            .filter(genre -> !newGenres.contains(genre))
                            .forEach(movie::removeGenre);

            // Add new a genre
            newGenres.stream()
                        .filter(genre -> !currentGenres.contains(genre))
                        .forEach(movie::addGenre);
        }

        Movie updatedMovie = movieRepository.save(movie);
        return mapMovieToDto(updatedMovie);
    }

    @Transactional
    public void deleteMovie(Long id, boolean force) {
        Movie movie = movieRepository.findById(id)
                                        .orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + id));

        if(!movie.getActors().isEmpty() || !movie.getGenres().isEmpty()) {
            if(force) {
                //Removie movie from all actor and genre associations
                Set<Actor> actors = new HashSet<>(movie.getActors());
                for (Actor actor : actors) {
                    actor.getMovies().remove(movie);
                }
                movie.getActors().clear();
                // movie.getActors().forEach(actor -> actor.getMovies().remove(movie));
                // movie.getActors().clear();
                // movie.getGenres().forEach(genre -> genre.getMovies().remove(movie));
                // movie.getGenres().clear();
            } else {
                throw new IllegalStateException("The movie cannot be deleted as it is associated with an actor and/or a genre. Use force=true to delete.");
            }
        }
        movieRepository.delete(movie);
    }

    @Transactional(readOnly = true)
    public long getActorCount() {
        return movieRepository.countActors();
    }

    @Transactional(readOnly = true)
    public long getGenreCount() {
        return movieRepository.countGenres();
    }

    @Transactional(readOnly = true)
    public long getMovieCount() {
        return movieRepository.countMovies();
    }

    public MovieStatsDTO getMovieStatistics() {
    long totalMovies = movieRepository.count();
    long totalGenres = genreRepository.count();
    long totalActors = actorRepository.count();
    return new MovieStatsDTO(totalMovies, totalGenres, totalActors);
}

@Transactional
public List<MovieSummaryDTO> searchMovies(String title, Long genreId, Long actorId, Integer releaseYear) {
    List<Movie> results = movieRepository.findAll(); // or write a proper search query

    return results.stream()
        .filter(movie ->
            (title == null || movie.getTitle().toLowerCase().contains(title.toLowerCase())) &&
            (genreId == null || movie.getGenres().stream().anyMatch(g -> g.getId().equals(genreId))) &&
            (actorId == null || movie.getActors().stream().anyMatch(a -> a.getId().equals(actorId))) &&
            (releaseYear == null || movie.getReleaseYear().equals(releaseYear))
        )
        .map(movie -> new MovieSummaryDTO(
            movie.getId(),
            movie.getTitle(),
            movie.getReleaseYear(),
            movie.getDuration(),
            movie.getActors().stream().map(Actor::getName).collect(Collectors.toList()),
            movie.getGenres().stream().map(Genre::getName).collect(Collectors.toList())
        ))
        .collect(Collectors.toList());
    }
}
