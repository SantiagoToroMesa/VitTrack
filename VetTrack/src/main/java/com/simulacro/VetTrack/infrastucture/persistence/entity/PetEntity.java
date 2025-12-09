package com.simulacro.VetTrack.infrastucture.persistence.entity;

import com.simulacro.VetTrack.domain.valueObjects.PetSpecie;
import com.simulacro.VetTrack.domain.valueObjects.PetState;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List; // Necesario para la relación 1-N

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pets")
public class PetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Ajuste 1: Usar EnumType.STRING para mapear el Enum a un String en la DB
    @Enumerated(EnumType.STRING)
    private PetSpecie specie;

    private String breed;

    // Ajuste 2: Asegurar que la edad sea obligatoria
    @Column(nullable = false)
    private int age;

    private String ownerName;

    // Ajuste 3: Documento obligatorio (nullable = false) y único (unique = true)
    @Column(nullable = false, unique = true)
    private String ownerDocument;

    // Ajuste 4: Usar EnumType.STRING
    @Enumerated(EnumType.STRING)
    private PetState status;

    // Ajuste 5: Implementación de la relación 1-N (Mascota 1 -> N Citas)
    // El 'mappedBy' apunta al campo 'pet' en la entidad AppointmentEntity.
    // Usamos FetchType.LAZY para evitar N+1 al cargar listas grandes.
    @OneToMany(mappedBy = "pet", fetch = FetchType.LAZY)
    private List<AppointmentEntity> appointments;
}