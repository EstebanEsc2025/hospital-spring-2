package com.example.gestioncitas.service;

import com.example.gestioncitas.entity.Paciente;

import java.util.List;


public interface PacienteService {
    List<Paciente> findAll();
    Paciente findById(Integer id);
    Paciente save(Paciente paciente);
    Paciente update(Integer id, Paciente paciente);
    void deleteById(Integer id);
}