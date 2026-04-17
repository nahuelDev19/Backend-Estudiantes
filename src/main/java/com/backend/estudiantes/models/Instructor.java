package com.backend.estudiantes.models;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "instructores")
public class Instructor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario_id", nullable = false,unique = true)
    private Usuario usuario;

    @Column(nullable = false)
    private String especialidad;

    @Column(name = "fecha_contratacion",nullable = false)
    private Date fechaContratacion;


}
