package com.simulacro.VetTrack.infrastucture.mapper;

import com.simulacro.VetTrack.domain.model.Pet;
import com.simulacro.VetTrack.domain.valueObjects.PetSpecie;
import com.simulacro.VetTrack.domain.valueObjects.PetState;
import com.simulacro.VetTrack.infrastucture.persistence.entity.PetEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T23:31:57-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.2 (Oracle Corporation)"
)
@Component
public class PetMapperImpl implements PetMapper {

    @Override
    public Pet toDomain(PetEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        PetSpecie specie = null;
        String breed = null;
        int age = 0;
        String ownerName = null;
        String ownerDocument = null;
        PetState status = null;

        id = entity.getId();
        name = entity.getName();
        specie = entity.getSpecie();
        breed = entity.getBreed();
        age = entity.getAge();
        ownerName = entity.getOwnerName();
        ownerDocument = entity.getOwnerDocument();
        status = entity.getStatus();

        Pet pet = new Pet( id, name, specie, breed, age, ownerName, ownerDocument, status );

        return pet;
    }

    @Override
    public PetEntity toEntity(Pet domain) {
        if ( domain == null ) {
            return null;
        }

        PetEntity petEntity = new PetEntity();

        petEntity.setId( domain.id() );
        petEntity.setName( domain.name() );
        petEntity.setSpecie( domain.specie() );
        petEntity.setBreed( domain.breed() );
        petEntity.setAge( domain.age() );
        petEntity.setOwnerName( domain.ownerName() );
        petEntity.setOwnerDocument( domain.ownerDocument() );
        petEntity.setStatus( domain.status() );

        return petEntity;
    }
}
