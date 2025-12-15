package com.example.gestioncitas.service.impl;

import com.example.gestioncitas.dto.CitaMedicaDTO;
import com.example.gestioncitas.entity.CitaMedica;
import com.example.gestioncitas.entity.Doctor;
import com.example.gestioncitas.entity.Paciente;
import com.example.gestioncitas.repository.CitaMedicaRepository;
import com.example.gestioncitas.repository.DoctorRepository;
import com.example.gestioncitas.repository.PacienteRepository;
import com.example.gestioncitas.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CitaMedicaServiceImpl implements CitaMedicaService {

    @Autowired
    private CitaMedicaRepository citaMedicaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public List<CitaMedica> findAll() {
        return citaMedicaRepository.findAll();
    }

    @Override
    public CitaMedica findById(String id) {
        return citaMedicaRepository.findById(id).orElse(null);
    }

    @Override
    public CitaMedica save(CitaMedicaDTO citaMedicaDTO) {
        CitaMedica citaMedica = new CitaMedica();
        citaMedica.setIdCita(citaMedicaDTO.getIdCita());
        citaMedica.setFecha(citaMedicaDTO.getFecha());
        citaMedica.setHora(citaMedicaDTO.getHora());
        citaMedica.setMotivo(citaMedicaDTO.getMotivo());


        Paciente paciente = pacienteRepository.findById(citaMedicaDTO.getIdPaciente())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        citaMedica.setPaciente(paciente);


        Doctor doctor = doctorRepository.findById(citaMedicaDTO.getIdDoctor())
                .orElseThrow(() -> new RuntimeException("Doctor no encontrado"));
        citaMedica.setDoctor(doctor);

        return citaMedicaRepository.save(citaMedica);
    }

    @Override
    public CitaMedica update(String id, CitaMedicaDTO citaMedicaDTO) {
        CitaMedica existingCita = citaMedicaRepository.findById(id).orElse(null);
        if (existingCita == null) {
            return null;
        }

        existingCita.setFecha(citaMedicaDTO.getFecha());
        existingCita.setHora(citaMedicaDTO.getHora());
        existingCita.setMotivo(citaMedicaDTO.getMotivo());

        if (citaMedicaDTO.getIdPaciente() != null) {
            Paciente paciente = pacienteRepository.findById(citaMedicaDTO.getIdPaciente())
                    .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
            existingCita.setPaciente(paciente);
        }

        if (citaMedicaDTO.getIdDoctor() != null) {
            Doctor doctor = doctorRepository.findById(citaMedicaDTO.getIdDoctor())
                    .orElseThrow(() -> new RuntimeException("Doctor no encontrado"));
            existingCita.setDoctor(doctor);
        }

        return citaMedicaRepository.save(existingCita);
    }

    @Override
    public void deleteById(String id) {
        citaMedicaRepository.deleteById(id);
    }

    @Override
    public List<CitaMedica> findByPaciente(Integer idPaciente) {
        return citaMedicaRepository.findByPacienteIdPaciente(idPaciente);
    }

    @Override
    public List<CitaMedica> findByDoctor(Integer idDoctor) {
        return citaMedicaRepository.findByDoctorIdDoctor(idDoctor);
    }
}