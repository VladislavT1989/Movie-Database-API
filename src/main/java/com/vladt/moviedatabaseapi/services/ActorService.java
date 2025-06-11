package com.vladt.moviedatabaseapi.services;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vladt.moviedatabaseapi.models.Actor;
import com.vladt.moviedatabaseapi.models.Movie;
import com.vladt.moviedatabaseapi.repositories.ActorRepository;
import com.vladt.moviedatabaseapi.repositories.MovieRepository;
import com.vladt.moviedatabaseapi.dto.ActorDTO;
import com.vladt.moviedatabaseapi.exceptions.ResourceNotFoundException;
import lombok.*;

@AllArgsConstructor
@Service
public class ActorService {
    private final ActorRepository actorRepository;
    private final MovieRepository movieRepository;

    //Helper Method to convert Model to DTO
    private ActorDTO convertToTDO(Actor actor) {
        return new ActorDTO(actor.getId(), actor.getName(), actor.getBirthDate());
    }

    //Helper Method to convert DTO to Model
    private Actor convertToModel(ActorDTO actorDTO) {
        Actor actor = new Actor(null, null);
        actor.setName(actorDTO.getName());
        actor.setBirthDate(actorDTO.getBirthDate());
        return actor;
    }

    //Create a new actor
    @Transactional
    public ActorDTO createActor(ActorDTO actorDTO) {
        Actor actor = convertToModel(actorDTO);
        Actor savedActor = actorRepository.save(actor);
        return convertToTDO(savedActor);
    }

    //Get all actors
    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    //Get actor by ID
    public Actor getActorById(Long id) {
        return actorRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Actor not found with ID: " + id));
    }

    //Get actor by name (partial match, case insensitive)
    public List<Actor> getActorsByName(String name) {
        return actorRepository.findByNameContainingIgnoreCase(name);
    }

    //Get all movies an actor has appeared in
    public Set<Movie> getMoviesByActorId(Long actorId) {
        Actor actor = getActorById(actorId);
        return actor.getMovies();
    }

    //Update actor details (partial update)
    @Transactional
    public Actor updateActor(Long id, Actor actorDetails, List<Long> movieIds) {
        Actor actor = getActorById(id);

        //Update available basic fields
        if(actorDetails.getName() != null) {
            actor.setName(actorDetails.getName());
        }

        if(actorDetails.getBirthDate() != null) {
            actor.setBirthDate(actorDetails.getBirthDate());
        }

        return actorRepository.save(actor);
    }

    //Delete actor by ID
    @Transactional
    public void deleteActor(Long id, boolean force) {
        Actor actor = getActorById(id);
        Set<Movie> associatedMovies = actor.getMovies();

        if(!associatedMovies.isEmpty()) {
            if(force) {
                //Force deletion of association from movies
                for (Movie movie : associatedMovies) {
                    movie.getActors().remove(actor);
                    movieRepository.save(movie);
                }
                actorRepository.delete(actor);
            } else {
                // Default behavior: cannot delete if associated movies exist
                throw new IllegalStateException(
                    String.format("Unable to delete actor '%s' as they are associated with %d movies",
                                  actor.getName(), associatedMovies.size()));
            }
        } else {
            //Proceed with deletion due to no associated movies
            actorRepository.delete(actor); 
        }
    }
}
