package com.simulacro.VetTrack.application.port.out;

import com.simulacro.VetTrack.domain.model.Appointment;

import java.util.List; // Importar List para las consultas de colecciones
import java.util.Optional;

public interface AppointmentRepositoryPort {

    Appointment save(Appointment appointment);

    Optional<Appointment> findById(Long id);

    // --- Métodos AÑADIDOS para el Control de Acceso (Roles) ---

    /**
     * Devuelve todas las citas (para el rol ADMIN).
     */
    List<Appointment> findAll();


    List<Appointment> findAppointmentsByPetOwnerDocument(String ownerDocument); // <-- CORREGIDO
    /**
     * Busca citas asignadas a un veterinario específico (para el rol VETERINARIO).
     * @param veterinarianId ID del veterinario. Asumimos que es el mismo ID que el UserEntity.
     */
    List<Appointment> findAppointmentsByVeterinarianId(Long veterinarianId);
}