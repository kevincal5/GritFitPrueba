package com.sistema.gritfitprueba.model;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "uuid",unique = true, nullable = false, updatable = false,insertable = true)
    @Generated(event = EventType.INSERT)
    private UUID uuid;

    @Column(name = "username")
    private String nombre;
    private String password;
    private String email;
}
