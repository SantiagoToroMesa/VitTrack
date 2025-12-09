package com.simulacro.VetTrack.infrastucture.mapper;

import com.simulacro.VetTrack.domain.model.Veterinarian;
import com.simulacro.VetTrack.infrastucture.persistence.entity.VeterinarianEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T23:31:58-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.2 (Oracle Corporation)"
)
@Component
public class VeterinarianMapperImpl implements VeterinarianMapper {

    @Override
    public Veterinarian toDomain(VeterinarianEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        String specialty = null;

        id = entity.getId();
        name = entity.getName();
        specialty = entity.getSpecialty();

        Veterinarian veterinarian = new Veterinarian( id, name, specialty );

        return veterinarian;
    }

    @Override
    public VeterinarianEntity toEntity(Veterinarian domain) {
        if ( domain == null ) {
            return null;
        }

        VeterinarianEntity veterinarianEntity = new VeterinarianEntity();

        veterinarianEntity.setId( domain.id() );
        veterinarianEntity.setName( domain.name() );
        veterinarianEntity.setSpecialty( domain.specialty() );

        return veterinarianEntity;
    }
}
