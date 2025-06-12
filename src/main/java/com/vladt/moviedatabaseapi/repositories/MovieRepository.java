package com.vladt.moviedatabaseapi.repositories;

import java.util.List;
// import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vladt.moviedatabaseapi.models.Movie;


@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    boolean existsByTitle(String title); //Check for duplicated movie titles

    // Custom method. Find movies by genre ID
    @Query("SELECT m FROM Movie m JOIN m.genres g WHERE g.id = :genreId")
    List<Movie> findByGenreId(@Param("genreId") Long genreId);
    // Find movies by title (case-insensitive, partial match)
    List<Movie> findByTitleContainingIgnoreCase(String title);
    // Find movies by title and year
    List<Movie> findByTitleIgnoreCaseAndReleaseYear(String title, Integer releaseYear);
    
    // Find movies by release year
    List<Movie> findByReleaseYear(Integer releaseYear);
    
    // Custom method. Find movies by actor ID
    @Query("SELECT m FROM Movie m JOIN m.actors a WHERE a.id = :actorId")
    List<Movie> findByActorId(@Param("actorId") Long actorId);
    
    // Count methods for statistics
    @Query("SELECT COUNT(m) FROM Movie m")
    long countMovies();
    
    @Query("SELECT COUNT(DISTINCT g) FROM Movie m JOIN m.genres g")
    long countGenres();
    
    @Query("SELECT COUNT(DISTINCT a) FROM Movie m JOIN m.actors a")
    long countActors();

    @Query("""
    SELECT DISTINCT m FROM Movie m
    LEFT JOIN FETCH m.actors
    LEFT JOIN FETCH m.genres
    WHERE (:title IS NULL OR LOWER(m.title) LIKE LOWER(CONCAT('%', :title, '%')))
    """)
    List<Movie> searchMovies(@Param("title") String title);

}
