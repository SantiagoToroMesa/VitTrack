package com.simulacro.VetTrack.infrastucture.mapper;

import com.simulacro.VetTrack.domain.model.Pet;
import com.simulacro.VetTrack.infrastucture.persistence.entity.PetEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PetMapper {

    // Convierte PetEntity (DB) a Pet (Dominio)
    Pet toDomain(PetEntity entity);

    // Convierte Pet (Dominio) a PetEntity (para guardar)
    PetEntity toEntity(Pet domain);
}