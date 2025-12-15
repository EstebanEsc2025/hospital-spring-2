package com.example.gestioncitas.controller;

import com.example.gestioncitas.entity.Especialidad;
import com.example.gestioncitas.service.EspecialidadService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import java.util.List;

@RestController
@RequestMapping("/especialidades")
public class EspecialidadController {

    @Autowired
    private EspecialidadService especialidadService;


    @GetMapping
    public ResponseEntity<List<Especialidad>> getAllEspecialidades(
            @RequestParam(required = false) Integer limit) {

        List<Especialidad> especialidades;
        if (limit != null && limit > 0) {
            especialidades = especialidadService.findAllWithLimit(limit);
        } else {
            especialidades = especialidadService.findAll();
        }
        return new ResponseEntity<>(especialidades, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Especialidad> getEspecialidadById(@PathVariable String id) {
        Especialidad especialidad = especialidadService.findById(id);
        if (especialidad != null) {
            return new ResponseEntity<>(especialidad, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @PostMapping
    public ResponseEntity<Especialidad> createEspecialidad(@RequestBody Especialidad especialidad) {
        Especialidad savedEspecialidad = especialidadService.save(especialidad);
        return new ResponseEntity<>(savedEspecialidad, HttpStatus.CREATED);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Especialidad> updateEspecialidad(@PathVariable String id, @RequestBody Especialidad especialidad) {
        Especialidad updatedEspecialidad = especialidadService.update(id, especialidad);
        if (updatedEspecialidad != null) {
            return new ResponseEntity<>(updatedEspecialidad, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEspecialidad(@PathVariable String id) {
        especialidadService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}