package com.simulacro.VetTrack.domain.model;

import com.simulacro.VetTrack.domain.valueObjects.AppointmentState;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

public record Appointment(
        Long id,
        Pet pet,
        Veterinarian veterinarian,
        LocalDate date,
        LocalTime time,
        String reason,
        Optional<Diagnosis> diagnosis,
        AppointmentState state

) {
    // 1. Método de Fábrica faltante (Utilizado en el Service para iniciar el objeto)
    public static Appointment createPending(
            Pet pet, Long veterinarianId, LocalDate date, LocalTime time, String reason) {

        // NOTA: Debes cargar el modelo Veterinarian real aquí o en el adaptador
        // Por simplicidad, asumimos que se puede crear un objeto Veterinarian stub.
        Veterinarian vetStub = new Veterinarian(veterinarianId, "Pending Vet", "N/A");

        return new Appointment(
                null, // ID nulo, será generado por la DB
                pet,
                vetStub,
                date,
                time,
                reason,
                Optional.empty(),
                AppointmentState.pending // Estado inicial
        );
    }

    // 2. Método de Transición de Estado faltante
    public Appointment changeState(AppointmentState newState) {
        // Devuelve una nueva instancia de Appointment con el estado cambiado
        return new Appointment(
                this.id,
                this.pet,
                this.veterinarian,
                this.date,
                this.time,
                this.reason,
                this.diagnosis,
                newState // Nuevo estado
        );
    }
    public Appointment registerDiagnosis(Diagnosis newDiagnosis) {
        if (this.state() != AppointmentState.confirmed) {
            throw new IllegalStateException("Solo se puede registrar diagnóstico en citas confirmadas.");
        }
        return new Appointment(
                this.id,
                this.pet,
                this.veterinarian,
                this.date,
                this.time,
                this.reason,
                Optional.of(newDiagnosis),
                AppointmentState.finished
        );
    }
}
