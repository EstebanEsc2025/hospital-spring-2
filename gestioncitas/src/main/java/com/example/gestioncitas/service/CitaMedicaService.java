package com.example.gestioncitas.service;

import com.example.gestioncitas.dto.CitaMedicaDTO;
import com.example.gestioncitas.entity.CitaMedica;

import java.util.List;

public interface CitaMedicaService {
    List<CitaMedica> findAll();
    CitaMedica findById(String id);
    CitaMedica save(CitaMedicaDTO citaMedicaDTO);
    CitaMedica update(String id, CitaMedicaDTO citaMedicaDTO);
    void deleteById(String id);
    List<CitaMedica> findByPaciente(Integer idPaciente);
    List<CitaMedica> findByDoctor(Integer idDoctor);
}