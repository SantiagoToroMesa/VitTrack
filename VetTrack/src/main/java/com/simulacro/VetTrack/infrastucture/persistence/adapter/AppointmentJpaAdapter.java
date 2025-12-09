package com.simulacro.VetTrack.infrastucture.persistence.adapter;

import com.simulacro.VetTrack.application.port.out.AppointmentRepositoryPort;
import com.simulacro.VetTrack.domain.model.Appointment;
import com.simulacro.VetTrack.infrastucture.mapper.AppointmentMapper;
import com.simulacro.VetTrack.infrastucture.persistence.entity.AppointmentEntity;
import com.simulacro.VetTrack.infrastucture.persistence.repository.AppointmentJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class AppointmentJpaAdapter implements AppointmentRepositoryPort {

    private final AppointmentJpaRepository jpaAppointmentRepository;
    private final AppointmentMapper appointmentMapper;

    // Constructor que Spring usa para inyectar las dependencias
    public AppointmentJpaAdapter(
            AppointmentJpaRepository jpaAppointmentRepository,
            AppointmentMapper appointmentMapper
    ) {
        this.jpaAppointmentRepository = jpaAppointmentRepository;
        this.appointmentMapper = appointmentMapper;
    }

    @Override
    public Appointment save(Appointment appointment) {
        // Mapeo Dominio -> Entidad
        var entity = appointmentMapper.toEntity(appointment);

        // Persistencia (JPA)
        var savedEntity = jpaAppointmentRepository.save(entity);

        // Mapeo Entidad -> Dominio y retorno
        return appointmentMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Appointment> findById(Long id) {
        // Busca Entidad y mapea a Dominio
        return jpaAppointmentRepository.findById(id)
                .map(appointmentMapper::toDomain);
    }

    @Override
    public List<Appointment> findAll() {
        // 1. Traer todas las Entidades
        List<AppointmentEntity> entities = jpaAppointmentRepository.findAll();
        // 2. Mapear la lista de Entidades a lista de Dominio y retornar
        return entities.stream()
                .map(appointmentMapper::toDomain)
                .toList();
    }

    // 🎯 Implementación del método para el rol DUENO
    @Override
    public List<Appointment> findAppointmentsByPetOwnerDocument(String ownerDocument) {
        // 1. Usar el repositorio JPA para filtrar por el documento del dueño
        List<AppointmentEntity> entities = jpaAppointmentRepository.findByPetOwnerDocument(ownerDocument);

        // 2. Mapear la lista de Entidades a lista de Dominio y retornar
        return entities.stream()
                .map(appointmentMapper::toDomain)
                .toList();
    }


    @Override
    public List<Appointment> findAppointmentsByVeterinarianId(Long veterinarianId) {
        // 1. Usar la consulta de Spring Data JPA por ID de veterinario
        List<AppointmentEntity> entities = jpaAppointmentRepository.findByVeterinarianId(veterinarianId);
        // 2. Mapear la lista y retornar
        return entities.stream()
                .map(appointmentMapper::toDomain)
                .toList();
    }

    // ... findById y save (no cambian) ...
}