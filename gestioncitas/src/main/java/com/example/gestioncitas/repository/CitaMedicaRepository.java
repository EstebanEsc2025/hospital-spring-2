package com.example.gestioncitas.repository;

import com.example.gestioncitas.entity.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CitaMedicaRepository extends JpaRepository<CitaMedica, String> {


    List<CitaMedica> findByPacienteIdPaciente(Integer idPaciente);


    List<CitaMedica> findByDoctorIdDoctor(Integer idDoctor);
}