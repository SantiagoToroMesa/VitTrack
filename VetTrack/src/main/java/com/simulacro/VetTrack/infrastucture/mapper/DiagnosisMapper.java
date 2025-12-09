package com.simulacro.VetTrack.infrastucture.mapper;

import com.simulacro.VetTrack.domain.model.Diagnosis;
import com.simulacro.VetTrack.infrastucture.persistence.entity.DiagnosisEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.Optional;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DiagnosisMapper {

    Diagnosis toDomain(DiagnosisEntity entity);
    DiagnosisEntity toEntity(Diagnosis domain);

    // Método Auxiliar REQUERIDO: Convierte Entidad (que puede ser nula) a Optional de Dominio
    default Optional<Diagnosis> map(DiagnosisEntity entity) {
        if (entity == null) {
            return Optional.empty();
        }
        // Usa el método toDomain para la conversión si no es nulo
        return Optional.of(toDomain(entity));
    }

    // Método Auxiliar REQUERIDO: Convierte Optional de Dominio a Entidad (que puede ser nula)
    default DiagnosisEntity map(Optional<Diagnosis> optional) {
        // Si el Optional está presente, mapea el contenido a Entidad; de lo contrario, retorna null.
        return optional.map(this::toEntity).orElse(null);
    }
}