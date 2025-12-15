package com.example.gestioncitas.service.impl;

import com.example.gestioncitas.entity.Especialidad;
import com.example.gestioncitas.repository.EspecialidadRepository;
import com.example.gestioncitas.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadServiceImpl implements EspecialidadService {

    @Autowired
    private EspecialidadRepository especialidadRepository;

    @Override
    public List<Especialidad> findAll() {
        return especialidadRepository.findAll();
    }

    @Override
    public List<Especialidad> findAllWithLimit(Integer limit) {
        List<Especialidad> especialidades = especialidadRepository.findAll();
        if (limit != null && limit > 0 && limit < especialidades.size()) {
            return especialidades.subList(0, limit);
        }
        return especialidades;
    }

    @Override
    public Especialidad findById(String id) {
        return especialidadRepository.findById(id).orElse(null);
    }

    @Override
    public Especialidad save(Especialidad especialidad) {
        return especialidadRepository.save(especialidad);
    }

    @Override
    public Especialidad update(String id, Especialidad especialidad) {
        if (especialidadRepository.existsById(id)) {
            especialidad.setIdEspecialidad(id);
            return especialidadRepository.save(especialidad);
        }
        return null;
    }

    @Override
    public void deleteById(String id) {
        especialidadRepository.deleteById(id);
    }
}
