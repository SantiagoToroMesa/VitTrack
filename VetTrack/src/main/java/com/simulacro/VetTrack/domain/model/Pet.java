package com.simulacro.VetTrack.domain.model;

import com.simulacro.VetTrack.domain.valueObjects.PetSpecie;
import com.simulacro.VetTrack.domain.valueObjects.PetState;

public record Pet(
        Long id,
        String name,
        PetSpecie specie,
        String breed,
        int age,
        String ownerName,
        String ownerDocument,
        PetState status
) {
}
