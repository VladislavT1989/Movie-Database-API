package com.vladt.moviedatabaseapi.repositories;

import com.vladt.moviedatabaseapi.dto.ActorDTO;
import com.vladt.moviedatabaseapi.models.Actor;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {

    @Query("SELECT new com.vladt.moviedatabaseapi.dto.ActorDTO(a.id, a.name, a.birthDate) FROM Actor a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))")
List<ActorDTO> findByNameContainingIgnoreCaseAsDTO(@Param("name") String name);


    @Query("SELECT new com.vladt.moviedatabaseapi.dto.ActorDTO(a.id, a.name, a.birthDate) FROM Actor a JOIN a.movies m WHERE m.id = :movieId")
List<ActorDTO> findByMovieId(@Param("movieId") Long movieId);

    @Query("SELECT new com.vladt.moviedatabaseapi.dto.ActorDTO(a.id, a.name, a.birthDate) FROM Actor a JOIN a.movies m WHERE LOWER(m.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<ActorDTO> findByMovieTitle(@Param("title") String title);

}
