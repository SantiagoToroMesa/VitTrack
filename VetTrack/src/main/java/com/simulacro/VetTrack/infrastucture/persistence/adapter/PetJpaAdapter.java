package com.simulacro.VetTrack.infrastucture.persistence.adapter;

import com.simulacro.VetTrack.application.port.out.PetRepositoryPort;
import com.simulacro.VetTrack.domain.model.Pet;
import com.simulacro.VetTrack.infrastucture.mapper.PetMapper;
import com.simulacro.VetTrack.infrastucture.persistence.repository.JpaPetRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PetJpaAdapter implements PetRepositoryPort {

    private final JpaPetRepository jpaPetRepository;
    private final PetMapper petMapper;

    public PetJpaAdapter(JpaPetRepository jpaPetRepository, PetMapper petMapper) {
        this.jpaPetRepository = jpaPetRepository;
        this.petMapper = petMapper;
    }

    @Override
    public Optional<Pet> findById(Long id) {
        // Busca la entidad y usa MapStruct para convertir el resultado a un objeto de Dominio (Pet)
        return jpaPetRepository.findById(id)
                .map(petMapper::toDomain);
    }

    // Necesitamos el método save para completar el puerto (aunque no se usa en el caso de uso actual)
    @Override
    public Pet save(Pet pet) {
        // Convertimos Dominio a Entidad, guardamos, y convertimos de vuelta a Dominio
        var entity = petMapper.toEntity(pet);
        var savedEntity = jpaPetRepository.save(entity);
        return petMapper.toDomain(savedEntity);
    }
}