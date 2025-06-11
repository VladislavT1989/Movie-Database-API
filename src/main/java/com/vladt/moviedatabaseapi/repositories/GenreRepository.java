package com.vladt.moviedatabaseapi.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vladt.moviedatabaseapi.models.Genre;

@Repository
public interface  GenreRepository extends JpaRepository<Genre, Long>{
    // Methods that may return null use Optional as return type
    Optional<Genre> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}
