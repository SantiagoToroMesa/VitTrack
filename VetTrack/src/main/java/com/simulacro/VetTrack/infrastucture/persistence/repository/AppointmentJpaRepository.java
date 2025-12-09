package com.simulacro.VetTrack.infrastucture.persistence.repository;

import com.simulacro.VetTrack.infrastucture.persistence.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentJpaRepository extends JpaRepository<AppointmentEntity, Long> {
    List<AppointmentEntity> findByPetOwnerDocument(String ownerDocument);
    // 2. Consulta para el rol VETERINARIO:
    // Debe buscar citas asignadas a un veterinario específico.
    List<AppointmentEntity> findByVeterinarianId(Long veterinarianId);
}
