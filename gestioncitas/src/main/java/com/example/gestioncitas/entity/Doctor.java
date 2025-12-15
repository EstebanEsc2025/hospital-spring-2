package com.example.gestioncitas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "doctores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_doctor")
    private Integer idDoctor;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(name = "tarjeta_professional", nullable = false, unique = true, length = 20)
    private String tarjetaProfessional;

    @Column(length = 15)
    private String telefono;

    @Column(length = 100)
    private String correo;

    @ManyToOne
    @JoinColumn(name = "id_especialidad", referencedColumnName = "id_especialidad", nullable = false)
    private Especialidad especialidad;
}