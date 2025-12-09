package com.simulacro.VetTrack.infrastucture.rest.dto;

// DTO del proyecto 8080, para recibir la respuesta del servicio 8090
public record AvailabilityResponseDTO(
        // Cambiado de 'veterinarioId' a 'veterinarianId'
        Long veterinarianId,

        // Cambiado de 'disponible' a 'available'
        boolean available,

        // Cambiado de 'motivo' a 'reason'
        String reason
) {}