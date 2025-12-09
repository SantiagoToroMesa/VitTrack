package com.simulacro.VetTrack.domain.model;

public record Diagnosis(
        Long id,
        String description,
        String suggestedTreatment,
        String recommendations
) {
}