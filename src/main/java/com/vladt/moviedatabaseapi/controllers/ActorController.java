package com.vladt.moviedatabaseapi.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vladt.moviedatabaseapi.dto.ActorDTO;
import com.vladt.moviedatabaseapi.models.Actor;
import com.vladt.moviedatabaseapi.services.ActorService;

import jakarta.validation.Valid;
import lombok.*;

@AllArgsConstructor
//REST Controller that provides Endpoints for CRUD operations for genres
@RestController
@RequestMapping("/api/actors")
public class ActorController {
    private final ActorService actorService;

    // public ActorController(ActorService actorService) {
    //     this.actorService = actorService;
    // }

    //Create a new actor
    @PostMapping
    public ResponseEntity<ActorDTO> createActor(@Valid @RequestBody ActorDTO actorDTO) {
        ActorDTO createdActor = actorService.createActor(actorDTO);
        return new ResponseEntity<>(createdActor, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Actor>> getActors(@RequestParam(required = false) String name) {
        List<Actor> actors;
        if (name != null && !name.isEmpty()) {
            actors = actorService.getActorsByName(name);
        } else {
            actors = actorService.getAllActors();
        }
        return ResponseEntity.ok(actors);
    }

    //Get an actor by ID
    @GetMapping("/{id}")
    public ResponseEntity<Actor> getActorById(@PathVariable Long id) {
        Actor actor = actorService.getActorById(id);
        return ResponseEntity.ok(actor);
    }

    //Update an actor's details
    @PatchMapping("/{id}")
    public ResponseEntity<Actor> updateActor(
        @PathVariable Long id,
        @Valid @RequestBody Actor actor,
        @RequestParam(required = false) List<Long> movieIds
    ) {
        Actor updatedActor = actorService.updateActor(id, actor, movieIds);
        return ResponseEntity.ok(updatedActor);
    }

    //Delete an actor by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActor(@PathVariable Long id, @RequestParam(required = false, defaultValue = "false") boolean force) {
        actorService.deleteActor(id, force);
        return ResponseEntity.noContent().build();
    }
}
