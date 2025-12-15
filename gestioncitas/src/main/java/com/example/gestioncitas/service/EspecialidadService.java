package com.example.gestioncitas.service;

import com.example.gestioncitas.entity.Especialidad;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EspecialidadService {
    List<Especialidad> findAll();
    List<Especialidad> findAllWithLimit(Integer limit);
    Especialidad findById(String id);
    Especialidad save(Especialidad especialidad);
    Especialidad update(String id, Especialidad especialidad);
    void deleteById(String id);
}