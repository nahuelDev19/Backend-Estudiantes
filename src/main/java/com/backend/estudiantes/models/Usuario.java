package com.backend.estudiantes.models;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private String apellido;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role rol;
    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean activo=true;


    public String nombreCompleto(){
        return nombre+" "+ apellido;
    }


}
