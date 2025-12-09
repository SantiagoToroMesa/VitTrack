package com.simulacro.VetTrack.infrastucture.controller;

import com.simulacro.VetTrack.application.port.in.FindAppointmentUseCase;
import com.simulacro.VetTrack.application.port.in.RequestAppointmentUseCasePort;
import com.simulacro.VetTrack.domain.model.Appointment;
import com.simulacro.VetTrack.infrastucture.controller.dto.RequestAppointmentDTO;
import com.simulacro.VetTrack.infrastucture.security.model.UserEntity;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final RequestAppointmentUseCasePort requestAppointmentUseCase;
    private final FindAppointmentUseCase findAppointmentUseCase; // Inyecta el nuevo caso de uso

    public AppointmentController(RequestAppointmentUseCasePort requestAppointmentUseCase, FindAppointmentUseCase findAppointmentUseCase) {
        this.requestAppointmentUseCase = requestAppointmentUseCase;
        this.findAppointmentUseCase = findAppointmentUseCase;
    }


    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Appointment> requestAppointment(@Valid @RequestBody RequestAppointmentDTO dto) {

        // ESTA LLAMADA COINCIDE AHORA CON EL SERVICIO CORREGIDO:
        Appointment requestedAppointment = requestAppointmentUseCase.requestAppointment(
                dto.petId(),
                dto.veterinarianId(),
                dto.date(),
                dto.time(),
                dto.reason()
        );

        return new ResponseEntity<>(requestedAppointment, HttpStatus.CREATED);
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()") // Solo necesita estar autenticado, la lógica de negocio filtra el rol.
    public ResponseEntity<List<Appointment>> getAppointmentsByCurrentUser() {

        // 1. Obtener el usuario logeado del contexto de seguridad
        UserEntity currentUser = (UserEntity) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        String username = currentUser.getUsername();
        String role = currentUser.getRole();

        // 2. Llamar al caso de uso para obtener las citas filtradas
        List<Appointment> appointments = findAppointmentUseCase.findAppointmentsByCurrentUser(username, role);

        // 3. Devolver la respuesta
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }
}