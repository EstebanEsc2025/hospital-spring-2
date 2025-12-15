package com.example.gestioncitas.controller;

import com.example.gestioncitas.dto.CitaMedicaDTO;
import com.example.gestioncitas.entity.CitaMedica;
import com.example.gestioncitas.service.CitaMedicaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaMedicaController {

    @Autowired
    private CitaMedicaService citaMedicaService;


    @GetMapping
    public ResponseEntity<List<CitaMedica>> getAllCitas() {
        List<CitaMedica> citas = citaMedicaService.findAll();
        return new ResponseEntity<>(citas, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<CitaMedica> getCitaById(@PathVariable String id) {
        CitaMedica cita = citaMedicaService.findById(id);
        if (cita != null) {
            return new ResponseEntity<>(cita, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<CitaMedica>> getCitasByPaciente(@PathVariable Integer idPaciente) {
        List<CitaMedica> citas = citaMedicaService.findByPaciente(idPaciente);
        return new ResponseEntity<>(citas, HttpStatus.OK);
    }


    @GetMapping("/doctor/{idDoctor}")
    public ResponseEntity<List<CitaMedica>> getCitasByDoctor(@PathVariable Integer idDoctor) {
        List<CitaMedica> citas = citaMedicaService.findByDoctor(idDoctor);
        return new ResponseEntity<>(citas, HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<CitaMedica> createCita(@RequestBody CitaMedicaDTO citaMedicaDTO) {
        try {
            CitaMedica savedCita = citaMedicaService.save(citaMedicaDTO);
            return new ResponseEntity<>(savedCita, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<CitaMedica> updateCita(@PathVariable String id, @RequestBody CitaMedicaDTO citaMedicaDTO) {
        try {
            CitaMedica updatedCita = citaMedicaService.update(id, citaMedicaDTO);
            if (updatedCita != null) {
                return new ResponseEntity<>(updatedCita, HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCita(@PathVariable String id) {
        citaMedicaService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}