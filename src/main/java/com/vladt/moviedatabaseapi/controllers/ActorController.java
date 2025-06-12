package com.vladt.moviedatabaseapi.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vladt.moviedatabaseapi.dto.ActorDTO;
import com.vladt.moviedatabaseapi.dto.ActorUpdateDTO;
import com.vladt.moviedatabaseapi.services.ActorService;

import jakarta.validation.Valid;
import lombok.*;

@AllArgsConstructor
//REST Controller that provides Endpoints for CRUD operations for genres
@RestController
@RequestMapping("/api/actors")
public class ActorController {
    private final ActorService actorService;

    //Create a new actor
    @PostMapping
    public ResponseEntity<ActorDTO> createActor(@Valid @RequestBody ActorDTO actorDTO) {
        return new ResponseEntity<>(actorService.createActor(actorDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ActorDTO>> getActors(@RequestParam(required = false) String name) {
        return ResponseEntity.ok(
            name != null ? actorService.getActorsByName(name) : actorService.getAllActorAsDTO());
    }

    //Get an actor by ID
    @GetMapping("/{id}")
    public ResponseEntity<ActorDTO> getActorById(@PathVariable Long id) {
        return ResponseEntity.ok(actorService.getActorByIdAsDTO(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ActorDTO> updateActor(@PathVariable Long id,
                                                @Valid @RequestBody ActorUpdateDTO actorUpdateDTO) {
        return ResponseEntity.ok(actorService.updateActor(id, actorUpdateDTO));
    }

    //Delete an actor by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActor(@PathVariable Long id, @RequestParam(required = false, defaultValue = "false") boolean force) {
        actorService.deleteActor(id, force);
        return ResponseEntity.noContent().build();
    }
}
