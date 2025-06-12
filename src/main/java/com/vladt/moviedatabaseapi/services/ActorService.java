package com.vladt.moviedatabaseapi.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vladt.moviedatabaseapi.models.Actor;
import com.vladt.moviedatabaseapi.models.Movie;
import com.vladt.moviedatabaseapi.repositories.ActorRepository;
import com.vladt.moviedatabaseapi.repositories.MovieRepository;
import com.vladt.moviedatabaseapi.dto.ActorDTO;
import com.vladt.moviedatabaseapi.dto.ActorUpdateDTO;
import com.vladt.moviedatabaseapi.exceptions.ResourceNotFoundException;
import lombok.*;

@AllArgsConstructor
@Service
public class ActorService {
    private final ActorRepository actorRepository;
    private final MovieRepository movieRepository;

    private ActorDTO convertToDTO(Actor actor) {
        return new ActorDTO(actor.getId(), actor.getName(), actor.getBirthDate());
    }

    private Actor convertToEntity(ActorDTO actorDTO) {
        Actor actor = new Actor();
        actor.setName(actorDTO.getName());
        actor.setBirthDate(actorDTO.getBirthDate());
        return actor;
    }

    @Transactional
    public ActorDTO createActor(ActorDTO actorDTO) {
        Actor actor = convertToEntity(actorDTO);
        Actor savedActor = actorRepository.save(actor);
        return convertToDTO(savedActor);
    }

    public List<ActorDTO> getAllActorAsDTO() {
        return actorRepository.findAll()
                              .stream()
                              .map(this::convertToDTO)
                              .collect(Collectors.toList());
    }

    public ActorDTO getActorByIdAsDTO(Long id) {
        Actor actor = actorRepository.findById(id)
                                     .orElseThrow(() -> new ResourceNotFoundException("Actor not found with ID: " + id));
        return convertToDTO(actor);
    }

    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    public Actor getActorById(Long id) {
        return actorRepository.findById(id)
                              .orElseThrow(() -> new ResourceNotFoundException("Actor not found with ID: " + id));
    }

    public List<ActorDTO> getActorsByName(String name) {
        return actorRepository.findByNameContainingIgnoreCaseAsDTO(name);
    }

    public Set<Movie> getMoviesByActorId(Long actorId) {
        Actor actor = getActorById(actorId);
        return actor.getMovies();
    }

    @Transactional
    public ActorDTO updateActor(Long id, ActorUpdateDTO dto) {
        Actor actor = actorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id " + id));

        if (dto.getName() != null) actor.setName(dto.getName());
        if (dto.getBirthDate() != null) actor.setBirthDate(dto.getBirthDate());
        if (dto.getMovieIds() != null) {
            List<Movie> movies = movieRepository.findAllById(dto.getMovieIds());
            actor.setMovies(new HashSet<>(movies));
        }

        Actor updated = actorRepository.save(actor);
        return convertToDTO(updated);
    }

    @Transactional
    public void deleteActor(Long id, boolean force) {
        Actor actor = getActorById(id);
        Set<Movie> associatedMovies = actor.getMovies();

        if (!associatedMovies.isEmpty()) {
            if (force) {
                for (Movie movie : associatedMovies) {
                    movie.getActors().remove(actor);
                    movieRepository.save(movie);
                }
                actorRepository.delete(actor);
            } else {
                throw new IllegalStateException(
                    String.format("Unable to delete actor '%s' as they are associated with %d movies",
                            actor.getName(), associatedMovies.size()));
            }
        } else {
            actorRepository.delete(actor);
        }
    }
}

