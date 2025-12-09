package com.simulacro.VetTrack.infrastucture.mapper;

import com.simulacro.VetTrack.domain.model.Appointment;
import com.simulacro.VetTrack.domain.model.Diagnosis;
import com.simulacro.VetTrack.domain.model.Pet;
import com.simulacro.VetTrack.domain.model.Veterinarian;
import com.simulacro.VetTrack.domain.valueObjects.AppointmentState;
import com.simulacro.VetTrack.infrastucture.persistence.entity.AppointmentEntity;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T23:31:58-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.2 (Oracle Corporation)"
)
@Component
public class AppointmentMapperImpl implements AppointmentMapper {

    @Autowired
    private PetMapper petMapper;
    @Autowired
    private VeterinarianMapper veterinarianMapper;
    @Autowired
    private DiagnosisMapper diagnosisMapper;

    @Override
    public Appointment toDomain(AppointmentEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        Pet pet = null;
        Veterinarian veterinarian = null;
        LocalDate date = null;
        LocalTime time = null;
        String reason = null;
        Optional<Diagnosis> diagnosis = null;
        AppointmentState state = null;

        id = entity.getId();
        pet = petMapper.toDomain( entity.getPet() );
        veterinarian = veterinarianMapper.toDomain( entity.getVeterinarian() );
        date = entity.getDate();
        time = entity.getTime();
        reason = entity.getReason();
        diagnosis = diagnosisMapper.map( entity.getDiagnosis() );
        state = entity.getState();

        Appointment appointment = new Appointment( id, pet, veterinarian, date, time, reason, diagnosis, state );

        return appointment;
    }

    @Override
    public AppointmentEntity toEntity(Appointment domain) {
        if ( domain == null ) {
            return null;
        }

        AppointmentEntity appointmentEntity = new AppointmentEntity();

        appointmentEntity.setId( domain.id() );
        appointmentEntity.setPet( petMapper.toEntity( domain.pet() ) );
        appointmentEntity.setVeterinarian( veterinarianMapper.toEntity( domain.veterinarian() ) );
        appointmentEntity.setDate( domain.date() );
        appointmentEntity.setTime( domain.time() );
        appointmentEntity.setReason( domain.reason() );
        appointmentEntity.setState( domain.state() );
        appointmentEntity.setDiagnosis( diagnosisMapper.map( domain.diagnosis() ) );

        return appointmentEntity;
    }
}
