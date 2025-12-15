package com.example.gestioncitas.service;

import com.example.gestioncitas.dto.DoctorDTO;
import com.example.gestioncitas.entity.Doctor;

import java.util.List;

public interface DoctorService {
    List<Doctor> findAll();
    Doctor findById(Integer id);
    Doctor save(DoctorDTO doctorDTO);
    Doctor update(Integer id, DoctorDTO doctorDTO);
    void deleteById(Integer id);
}