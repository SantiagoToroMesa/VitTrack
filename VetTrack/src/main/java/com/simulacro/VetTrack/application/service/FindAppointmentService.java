package com.simulacro.VetTrack.application.service;

import com.simulacro.VetTrack.application.port.in.FindAppointmentUseCase;
import com.simulacro.VetTrack.application.port.out.AppointmentRepositoryPort;
import com.simulacro.VetTrack.domain.model.Appointment;
import com.simulacro.VetTrack.infrastucture.exception.ResourceNotFoundException;
import com.simulacro.VetTrack.infrastucture.security.model.UserEntity;
import com.simulacro.VetTrack.infrastucture.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FindAppointmentService implements FindAppointmentUseCase {

    private final AppointmentRepositoryPort appointmentRepository;
    private final UserRepository userRepository;

    @Override
    public List<Appointment> findAppointmentsByCurrentUser(String username, String role) {

        UserEntity currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Authentication user not found: " + username));

        // El ID es necesario para el Veterinario
        Long userId = currentUser.getId().longValue();

        // 🎯 OBTENER EL DOCUMENTO PARA EL DUEÑO
        // SU PENDIENTE: Ajustar esto según cómo se llame el campo del documento en UserEntity.
        // Usaremos username como un placeholder seguro si no hay campo 'document'.
        String userDocument = currentUser.getUsername();

        return switch (role) {
            case "ROLE_ADMIN" ->
                    appointmentRepository.findAll();

            case "ROLE_DUENO" ->
                // CORREGIDO: Usamos el método que acepta el documento (String)
                // Esto se mapea al findByPetOwnerDocument en JPA.
                    appointmentRepository.findAppointmentsByPetOwnerDocument(userDocument);

            case "ROLE_VETERINARIO" ->
                // Este sigue siendo por ID (asumiendo que veterinarianId en AppointmentEntity es el userId)
                    appointmentRepository.findAppointmentsByVeterinarianId(userId);

            default -> List.of();
        };
    }
}