package com.simulacro.VetTrack.infrastucture.security.model; // Ajusta el paquete si es necesario

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Data
@Table(name = "users")
public class UserEntity implements UserDetails {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private String username;

    private String password;

    // 🎯 NUEVO CAMPO: Documento de identificación (clave para el rol DUEÑO)
    @Column(unique = true) // Aseguramos que el documento sea único si lo usas como identificador principal
    private String document;

    private String role = "ROLE_USER";

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> this.role);
    }

    // Métodos de UserDetails (omitiendo la implementación por brevedad, asumo que son correctos)
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }
}