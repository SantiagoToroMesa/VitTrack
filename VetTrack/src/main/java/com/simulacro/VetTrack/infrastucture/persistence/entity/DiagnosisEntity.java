package com.simulacro.VetTrack.infrastucture.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "diagnoses")
public class DiagnosisEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campos de la entidad (Requisito 2: descripción, tratamiento sugerido, recomendaciones)
    @Column(nullable = false, length = 1000)
    private String description;

    @Column(length = 500)
    private String suggestedTreatment;

    @Column(length = 500)
    private String recommendations;

    // Relación 1-1 con AppointmentEntity.
    // **DiagnosisEntity es el lado dueño de la relación (almacena la FK: appointment_id)**
    // 'unique = true' asegura que una cita solo pueda tener un diagnóstico.
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointment_id", unique = true, nullable = false)
    private AppointmentEntity appointment;
}