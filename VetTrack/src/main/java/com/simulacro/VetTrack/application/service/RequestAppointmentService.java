package com.simulacro.VetTrack.application.service;

import com.simulacro.VetTrack.application.port.in.RequestAppointmentUseCasePort;
import com.simulacro.VetTrack.application.port.out.AppointmentRepositoryPort;
import com.simulacro.VetTrack.application.port.out.PetRepositoryPort;
import com.simulacro.VetTrack.application.port.out.VetAvailabilityPort;
import com.simulacro.VetTrack.domain.model.Appointment;
import com.simulacro.VetTrack.domain.model.AvailabilityCheckResult;
import com.simulacro.VetTrack.domain.model.Pet;
import com.simulacro.VetTrack.domain.valueObjects.AppointmentState;
import com.simulacro.VetTrack.domain.valueObjects.PetState;
// Eliminamos la importación del DTO de Infraestructura: AppointmentRequestDTO
import com.simulacro.VetTrack.infrastucture.exception.BusinessValidationException;
import com.simulacro.VetTrack.infrastucture.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class RequestAppointmentService implements RequestAppointmentUseCasePort {

    private final PetRepositoryPort petRepository;
    private final AppointmentRepositoryPort appointmentRepository;
    private final VetAvailabilityPort vetAvailabilityPort;

    // Constructor para inyección de los Puertos de Salida
    public RequestAppointmentService(
            PetRepositoryPort petRepository,
            AppointmentRepositoryPort appointmentRepository,
            VetAvailabilityPort vetAvailabilityPort) {
        this.petRepository = petRepository;
        this.appointmentRepository = appointmentRepository;
        this.vetAvailabilityPort = vetAvailabilityPort;
    }


    @Transactional // Hace que todo el proceso sea atómico
    @Override
    public Appointment requestAppointment(
            Long petId,
            Long veterinarianId,
            LocalDate date,
            LocalTime time,
            String reason
    ) {

        // 1. Cargar Mascota y Validación de Regla de Negocio (Mascota ACTIVA)
        Pet pet = petRepository.findById(petId) // <-- Usando el parámetro 'petId'
                .orElseThrow(() -> new ResourceNotFoundException("pet dont find with the id: " + petId));

        if (pet.status() != PetState.active) {
            throw new BusinessValidationException("the pet should be active ");
        }

        // 2. Verificar Disponibilidad del Veterinario (Llamada a Puerto Externo)
        // Usamos los parámetros primitivos, no un DTO.
        AvailabilityCheckResult availability = vetAvailabilityPort.checkAvailability(
                veterinarianId,
                date,
                time
        );

        // 3. Crear el Modelo de Dominio de la Cita (Estado PENDIENTE inicial)
        Appointment newAppointment = Appointment.createPending(
                pet,
                veterinarianId,
                date,
                time,
                reason
        );

        // 4. Decisión de Negocio y Transición de Estado (CONFIRMADA o RECHAZADA)
        if (availability.isAvailable()) {
            newAppointment = newAppointment.changeState(AppointmentState.confirmed);
        } else {
            newAppointment = newAppointment.changeState(AppointmentState.canceled);
        }

        // 5. Persistir el resultado (Puerto de Persistencia)
        return appointmentRepository.save(newAppointment);
    }
}