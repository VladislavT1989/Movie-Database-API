package com.vladt.moviedatabaseapi.repositories;

import com.vladt.moviedatabaseapi.models.Actor;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {
    List<Actor> findByNameContainingIgnoreCase(String name);

    //Custom methods
    @Query("SELECT a FROM Actor a JOIN a.movies m WHERE m.id = :movieId")
    List<Actor> findByMovieId(@Param("movieId") Long movieId);
    
    @Query("SELECT a FROM Actor a JOIN a.movies m WHERE LOWER(m.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<Actor> findByMovieTitle(@Param("title") String title);
}
