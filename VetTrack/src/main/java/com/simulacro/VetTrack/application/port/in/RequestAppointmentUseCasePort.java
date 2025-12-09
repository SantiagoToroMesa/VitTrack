package com.simulacro.VetTrack.application.port.in;

import com.simulacro.VetTrack.domain.model.Appointment;

// Versión Hexagonal Correcta:
// La interfaz NO importa NINGÚN DTO de infraestructura.
public interface RequestAppointmentUseCasePort {
    Appointment requestAppointment(
            Long petId,
            Long veterinarianId,
            java.time.LocalDate date,
            java.time.LocalTime time,
            String reason
    );
}
