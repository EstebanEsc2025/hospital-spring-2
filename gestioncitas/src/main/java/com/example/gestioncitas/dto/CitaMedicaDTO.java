package com.example.gestioncitas.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CitaMedicaDTO {
    private String idCita;
    private Integer idPaciente;
    private Integer idDoctor;
    private LocalDate fecha;
    private LocalTime hora;
    private String motivo;
}