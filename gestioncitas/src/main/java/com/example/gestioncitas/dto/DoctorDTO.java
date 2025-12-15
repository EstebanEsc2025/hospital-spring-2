package com.example.gestioncitas.dto;

import lombok.Data;

@Data
public class DoctorDTO {
    private String nombre;
    private String tarjetaProfessional;
    private String telefono;
    private String correo;
    private String idEspecialidad;
}