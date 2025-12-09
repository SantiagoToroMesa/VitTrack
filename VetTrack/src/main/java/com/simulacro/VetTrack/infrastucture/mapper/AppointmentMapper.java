package com.simulacro.VetTrack.infrastucture.mapper;

import com.simulacro.VetTrack.domain.model.Appointment;
import com.simulacro.VetTrack.infrastucture.persistence.entity.AppointmentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        // Usamos los mappers de las sub-entidades para que MapStruct sepa cómo convertir PetEntity a Pet.
        uses = {PetMapper.class, VeterinarianMapper.class, DiagnosisMapper.class})
public interface AppointmentMapper {

    // Al no usar @Mapping, MapStruct asume que los nombres son iguales:
    // AppointmentEntity.pet <-> Appointment.pet
    Appointment toDomain(AppointmentEntity entity);

    AppointmentEntity toEntity(Appointment domain);
}