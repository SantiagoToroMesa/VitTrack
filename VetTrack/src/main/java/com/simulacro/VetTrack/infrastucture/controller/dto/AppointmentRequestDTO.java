package com.simulacro.VetTrack.infrastucture.controller.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO para recibir los datos de una solicitud de nueva cita a través del controlador REST.
 */
public record AppointmentRequestDTO(

        @NotNull(message = "the pet id couldn't be null")
        Long petId,

        @NotNull(message = "the veterinarian is require")
        Long veterinarianId,

        @NotNull(message = "the date is required.")
        @Future(message = "the date should be future.") // Validación útil para citas
        LocalDate date,

        @NotNull(message = "the appointment time is required.")
        LocalTime time,

        @NotNull(message = "the date reason is required.")
        String reason
) {

}