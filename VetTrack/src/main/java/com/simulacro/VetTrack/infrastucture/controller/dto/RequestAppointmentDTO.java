package com.simulacro.VetTrack.infrastucture.controller.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;
import java.time.LocalTime;

public record RequestAppointmentDTO(
        @NotNull(message = "El ID de la mascota es obligatorio")
        @Positive(message = "El ID debe ser positivo")
        Long petId,

        // NUEVO CAMPO OBLIGATORIO
        @NotNull(message = "El ID del veterinario es obligatorio")
        @Positive(message = "El ID del veterinario debe ser positivo")
        Long veterinarianId,
        // FIN NUEVO CAMPO

        @NotNull(message = "La fecha de la cita es obligatoria")
        @FutureOrPresent(message = "La fecha debe ser hoy o en el futuro")
        LocalDate date,

        @NotNull(message = "La hora de la cita es obligatoria")
        LocalTime time,

        String reason
) {}