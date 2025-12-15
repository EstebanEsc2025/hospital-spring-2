package com.example.gestioncitas.service.impl;

import com.example.gestioncitas.dto.DoctorDTO;
import com.example.gestioncitas.entity.Doctor;
import com.example.gestioncitas.entity.Especialidad;
import com.example.gestioncitas.repository.DoctorRepository;
import com.example.gestioncitas.repository.EspecialidadRepository;
import com.example.gestioncitas.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private EspecialidadRepository especialidadRepository;

    @Override
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor findById(Integer id) {
        return doctorRepository.findById(id).orElse(null);
    }

    @Override
    public Doctor save(DoctorDTO doctorDTO) {
        Doctor doctor = new Doctor();
        doctor.setNombre(doctorDTO.getNombre());
        doctor.setTarjetaProfessional(doctorDTO.getTarjetaProfessional());
        doctor.setTelefono(doctorDTO.getTelefono());
        doctor.setCorreo(doctorDTO.getCorreo());


        Especialidad especialidad = especialidadRepository.findById(doctorDTO.getIdEspecialidad())
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));
        doctor.setEspecialidad(especialidad);

        return doctorRepository.save(doctor);
    }

    @Override
    public Doctor update(Integer id, DoctorDTO doctorDTO) {
        Doctor existingDoctor = doctorRepository.findById(id).orElse(null);
        if (existingDoctor == null) {
            return null;
        }

        existingDoctor.setNombre(doctorDTO.getNombre());
        existingDoctor.setTarjetaProfessional(doctorDTO.getTarjetaProfessional());
        existingDoctor.setTelefono(doctorDTO.getTelefono());
        existingDoctor.setCorreo(doctorDTO.getCorreo());

        if (doctorDTO.getIdEspecialidad() != null) {
            Especialidad especialidad = especialidadRepository.findById(doctorDTO.getIdEspecialidad())
                    .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));
            existingDoctor.setEspecialidad(especialidad);
        }

        return doctorRepository.save(existingDoctor);
    }

    @Override
    public void deleteById(Integer id) {
        doctorRepository.deleteById(id);
    }
}