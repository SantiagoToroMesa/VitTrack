package com.simulacro.VetTrack.infrastucture.rest.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import com.fasterxml.jackson.annotation.JsonFormat; // Asegúrate de añadir esto también, ¡es obligatorio!

public record AvailabilityRequestDTO(
        // Cambiado de 'veterinarioId' a 'veterinarianId'
        Long veterinarianId,

        // Cambiado de 'fecha' a 'date' y añadiendo el formato
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate date,

        // Cambiado de 'hora' a 'time' y añadiendo el formato
        @JsonFormat(pattern = "HH:mm:ss")
        LocalTime time
) {}