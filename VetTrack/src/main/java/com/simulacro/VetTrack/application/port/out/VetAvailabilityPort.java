package com.simulacro.VetTrack.application.port.out;

import com.simulacro.VetTrack.domain.model.AvailabilityCheckResult;
import java.time.LocalDate;
import java.time.LocalTime;

public interface VetAvailabilityPort {

    /**
     * Define la funcionalidad para verificar la disponibilidad de un veterinario
     * en un sistema externo.
     * * @param vetId ID del veterinario.
     * @param date Fecha solicitada.
     * @param time Hora solicitada.
     * @return Un objeto de Dominio con el resultado de la disponibilidad.
     */
    AvailabilityCheckResult checkAvailability(Long vetId, LocalDate date, LocalTime time);
}