package com.vladt.moviedatabaseapi.services;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.vladt.moviedatabaseapi.exceptions.ResourceNotFoundException;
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

    // public GenreService(GenreRepository genreRepository, MovieRepository movieRepository) {
    //     this.genreRepository = genreRepository;
    //     this.movieRepository = movieRepository;
    // }

    //Create a new genre
    @Transactional
    public Genre createGenre(Genre genre) {
        if (genreRepository.existsByNameIgnoreCase(genre.getName())) {
            throw new IllegalArgumentException("Genre with name '" + genre.getName() + "' already exists");
        }
        return genreRepository.save(genre);
    }

    //Get a list of all genres
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    //Get a genre by ID
    public Genre getGenreById(Long id) {
        return genreRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with ID: " + id));
    }

    //Get all movies in a specific genre
    public Set<Movie> getMoviesByGenreId(Long genreId) {
        Genre genre = getGenreById(genreId);
        return genre.getMovies();
    }

    //Update genre name
    @Transactional
    public Genre updateGenre(Long id, String newName) {
        Genre genre = getGenreById(id);

        //If it is not possible to change the genre name, return the genre
        if (genre.getName().equalsIgnoreCase(newName)) {
            return genre;
        }

        //Validation
        if (newName != null && newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre with name '" + newName + "' already exists");
        }

        genre.setName(newName);
        return genreRepository.save(genre);
    }

    //Delete genre ID with force option
    @Transactional
    public void deleteGenre(Long id, boolean force) {
        Genre genre = getGenreById(id);
        Set<Movie> associatedMovies = genre.getMovies();

        if(!associatedMovies.isEmpty()) {
            if(force) {
                // Remove association from movies if force deletion is true
                for (Movie movie : associatedMovies) {
                    movie.getGenres().remove(genre); 
                    movieRepository.save(movie); 
            }
            genreRepository.delete(genre);
        } else {
            // Default behavior: cannot delete if associated movies exist
                throw new IllegalStateException(
                    String.format("Cannot delete genre '%s' because it has %d associated movies",
                                  genre.getName(), associatedMovies.size())
                );
        }
    } else {
        // No associated movies, proceed with deletion
        genreRepository.delete(genre);
        }
    }
}
