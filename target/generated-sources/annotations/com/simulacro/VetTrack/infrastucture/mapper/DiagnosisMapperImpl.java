package com.simulacro.VetTrack.infrastucture.mapper;

import com.simulacro.VetTrack.domain.model.Diagnosis;
import com.simulacro.VetTrack.infrastucture.persistence.entity.DiagnosisEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T23:31:58-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.2 (Oracle Corporation)"
)
@Component
public class DiagnosisMapperImpl implements DiagnosisMapper {

    @Override
    public Diagnosis toDomain(DiagnosisEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String description = null;
        String suggestedTreatment = null;
        String recommendations = null;

        id = entity.getId();
        description = entity.getDescription();
        suggestedTreatment = entity.getSuggestedTreatment();
        recommendations = entity.getRecommendations();

        Diagnosis diagnosis = new Diagnosis( id, description, suggestedTreatment, recommendations );

        return diagnosis;
    }

    @Override
    public DiagnosisEntity toEntity(Diagnosis domain) {
        if ( domain == null ) {
            return null;
        }

        DiagnosisEntity diagnosisEntity = new DiagnosisEntity();

        diagnosisEntity.setId( domain.id() );
        diagnosisEntity.setDescription( domain.description() );
        diagnosisEntity.setSuggestedTreatment( domain.suggestedTreatment() );
        diagnosisEntity.setRecommendations( domain.recommendations() );

        return diagnosisEntity;
    }
}
