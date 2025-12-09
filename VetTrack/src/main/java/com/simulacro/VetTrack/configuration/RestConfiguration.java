package com.simulacro.VetTrack.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestConfiguration {

    /**
     * Define el RestTemplate como un Bean gestionado por Spring.
     * Esto permite inyectarlo en el VetAvailabilityRestAdapter y otros componentes.
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}