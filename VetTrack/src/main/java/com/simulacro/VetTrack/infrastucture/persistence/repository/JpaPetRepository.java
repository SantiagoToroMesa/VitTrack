package com.simulacro.VetTrack.infrastucture.persistence.repository;

import com.simulacro.VetTrack.infrastucture.persistence.entity.PetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaPetRepository extends JpaRepository<PetEntity, Long> {
}
