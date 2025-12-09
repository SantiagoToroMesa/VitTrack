package com.simulacro.VetTrack.application.port.out;

import com.simulacro.VetTrack.domain.model.Pet;

import java.util.Optional;

public interface PetRepositoryPort {
    Optional<Pet> findById(Long id);
    Pet save(Pet pet);
}
