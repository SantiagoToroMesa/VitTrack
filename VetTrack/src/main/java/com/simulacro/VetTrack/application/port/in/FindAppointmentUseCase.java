package com.simulacro.VetTrack.application.port.in;

import com.simulacro.VetTrack.domain.model.Appointment;

import java.util.List;

public interface FindAppointmentUseCase {
    List<Appointment> findAppointmentsByCurrentUser(String username, String role);
}
