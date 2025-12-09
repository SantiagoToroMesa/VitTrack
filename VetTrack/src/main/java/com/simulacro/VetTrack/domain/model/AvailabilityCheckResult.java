package com.simulacro.VetTrack.domain.model;

public record AvailabilityCheckResult(
        boolean isAvailable,
        String reason
) {
}