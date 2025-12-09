package com.simulacro.VetTrack.infrastucture.rest.adapter;

import com.simulacro.VetTrack.application.port.out.VetAvailabilityPort;
import com.simulacro.VetTrack.domain.model.AvailabilityCheckResult;
import com.simulacro.VetTrack.infrastucture.rest.dto.AvailabilityRequestDTO;
import com.simulacro.VetTrack.infrastucture.rest.dto.AvailabilityResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.ResourceAccessException;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class VetAvailabilityRestAdapter implements VetAvailabilityPort {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    // Constructor para inyección de dependencias
    public VetAvailabilityRestAdapter(RestTemplate restTemplate, @Value("${vet.availability.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    @Override
    public AvailabilityCheckResult checkAvailability(Long vetId, LocalDate date, LocalTime time) {

        // 1. Preparar la solicitud (Infrastructure DTO)
        AvailabilityRequestDTO request = new AvailabilityRequestDTO(vetId, date, time);
        String url = baseUrl + "/availability";

        AvailabilityResponseDTO responseDTO;

        try {
            // 2. Realizar la llamada POST (Adaptador)
            responseDTO = restTemplate.postForObject(
                    url,
                    request,
                    AvailabilityResponseDTO.class
            );
        } catch (ResourceAccessException e) {
            // Manejo de errores: si el servicio mock no está disponible (timeout, conexión)
            // Esto se mapea a un error que el Caso de Uso debería manejar.
            throw new RuntimeException("Error de conexión: El servicio de disponibilidad no está accesible.", e);
        } catch (Exception e) {
            // Otros errores HTTP (4xx, 5xx)
            throw new RuntimeException("Error al comunicarse con el servicio de disponibilidad: " + e.getMessage());
        }

        // Validación obligatoria para evitar NullPointerException
        if (responseDTO == null) {
            throw new RuntimeException("Respuesta nula del servicio de disponibilidad.");
        }

        // 3. Mapeo: Convertir el DTO de Infraestructura al Modelo de Dominio (Core)
        return new AvailabilityCheckResult(
                responseDTO.available(),
                responseDTO.reason()
        );
    }
}