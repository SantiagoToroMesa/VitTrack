package com.simulacro.VetTrack.infrastucture.persistence.entity;

import com.simulacro.VetTrack.domain.valueObjects.AppointmentState;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "appointments")
public class AppointmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación N-1: Muchas citas a una mascota
    // Lado dueño de la relación (almacena la FK: pet_id)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id", nullable = false)
    private PetEntity pet;

    // Relación N-1: Muchas citas a un veterinario
    // Lado dueño de la relación (almacena la FK: veterinarian_id)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veterinarian_id", nullable = false)
    private VeterinarianEntity veterinarian; // Asumimos que esta entidad existe

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private LocalTime time;

    private String reason;

    // Mapeo del Enum a String en la DB
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentState state;

    // Relación 1-1: Una cita tiene un diagnóstico (opcional)
    // Usamos mappedBy="appointment" para indicar que AppointmentEntity no es el dueño
    // de la FK aquí. La FK estará en DiagnosisEntity apuntando a appointment_id.
    // Cascade.ALL asegura que si se elimina la cita, el diagnóstico se elimina.
    @OneToOne(mappedBy = "appointment", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private DiagnosisEntity diagnosis; // Asumimos que esta entidad existe

    // NOTA: No necesitamos el campo 'diagnosis' del dominio (Optional<Diagnosis>) aquí,
    // ya que el mapeo JPA se encarga de que sea null si no existe la entidad DiagnosisEntity asociada.
}