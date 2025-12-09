package com.simulacro.VetTrack.infrastucture.security.repository;
import com.simulacro.VetTrack.infrastucture.security.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    Optional<UserEntity> findByUsername(String username);
}