package com.vladt.moviedatabaseapi.services;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.vladt.moviedatabaseapi.dto.GenreDTO;
import com.vladt.moviedatabaseapi.dto.MovieSummaryDTO;
import com.vladt.moviedatabaseapi.exceptions.ResourceNotFoundException;
import com.vladt.moviedatabaseapi.models.Actor;
import com.vladt.moviedatabaseapi.models.Genre;
import com.vladt.moviedatabaseapi.models.Movie;
import com.vladt.moviedatabaseapi.repositories.GenreRepository;
import com.vladt.moviedatabaseapi.repositories.MovieRepository;

import jakarta.transaction.Transactional;
import lombok.*;

@AllArgsConstructor
@Service
public class GenreService {
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;

    private GenreDTO convertToDTO(Genre genre) {
        return new GenreDTO(genre.getId(), genre.getName());
    }

    private Genre convertToEntity(GenreDTO genreDTO) {
        Genre genre = new Genre();
        genre.setName(genreDTO.getName());
        return genre;
    }
    
    //Create a new genre
    @Transactional
    public GenreDTO createGenre(GenreDTO genreDTO) {
        if (genreRepository.existsByNameIgnoreCase(genreDTO.getName())) {
            throw new IllegalArgumentException("Genre with name '" + genreDTO.getName() + "' already exists");
        }
        Genre genre = convertToEntity(genreDTO);
        Genre saved = genreRepository.save(genre);
        return convertToDTO(saved);
    }

    //Get a list of all genres
    public List<GenreDTO> getAllGenres() {
        return genreRepository.findAll()
                                .stream()
                                .map(this::convertToDTO)
                                .collect(Collectors.toList());
    }

    //Get a genre by ID
    public GenreDTO getGenreById(Long id) {
        Genre genre = genreRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with ID: " + id));
        return convertToDTO(genre);
    }

    public List<MovieSummaryDTO> getMoviesByGenreId(Long genreId) {
        Genre genre = genreRepository.findById(genreId)
            .orElseThrow(() -> new ResourceNotFoundException("Genre not found with ID: " + genreId));

        return genre.getMovies()
                    .stream()
                    .map(movie -> new MovieSummaryDTO(
                        movie.getId(), 
                        movie.getTitle(), 
                        movie.getReleaseYear(),
                        movie.getDuration(),
                        movie.getActors().stream().map(Actor::getName).toList(),
                        movie.getGenres().stream().map(Genre::getName).toList()))
                    .collect(Collectors.toList());
    }

    //Update genre name
    @Transactional
    public GenreDTO updateGenre(Long id, String newName) {
        Genre genre = genreRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Genre not found with ID: " + id));

        if (genre.getName().equalsIgnoreCase(newName)) {
            return convertToDTO(genre);
        }

        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre name must not be empty");
        }

        if (genreRepository.existsByNameIgnoreCase(newName)) {
            throw new IllegalArgumentException("Genre with name '" + newName + "' already exists");
        }

        genre.setName(newName);
        Genre updated = genreRepository.save(genre);
        return convertToDTO(updated);
    }

    //Delete genre ID with force option
    @Transactional
    public void deleteGenre(Long id, boolean force) {
     Genre genre = genreRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Genre not found with ID: " + id));

        Set<Movie> associatedMovies = genre.getMovies();

        if (!associatedMovies.isEmpty()) {
            if (force) {
                for (Movie movie : associatedMovies) {
                    movie.getGenres().remove(genre);
                    movieRepository.save(movie);
                }
                genreRepository.delete(genre);
            } else {
                throw new IllegalStateException(
                    String.format("Cannot delete genre '%s' because it has %d associated movies",
                        genre.getName(), associatedMovies.size())
                );
            }
        } else {
            genreRepository.delete(genre);
        }
    }
}
