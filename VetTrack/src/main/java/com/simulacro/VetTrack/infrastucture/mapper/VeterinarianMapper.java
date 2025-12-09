package com.simulacro.VetTrack.infrastucture.mapper;

import com.simulacro.VetTrack.domain.model.Veterinarian;
import com.simulacro.VetTrack.infrastucture.persistence.entity.VeterinarianEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

// infrastructure/mapper/VeterinarianMapper.java
// (Solo para que MapStruct sepa cómo convertir)
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface VeterinarianMapper {
    Veterinarian toDomain(VeterinarianEntity entity);
    VeterinarianEntity toEntity(Veterinarian domain);
}
