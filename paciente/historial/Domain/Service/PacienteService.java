package com.paciente.historial.Domain.Service;

import com.paciente.historial.Domain.Model.DTO.PacienteDTO;
import com.paciente.historial.Domain.Model.Entity.PacienteEntity;
import com.paciente.historial.Domain.Repository.PacientesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacientesRepository pacientesRepository;

    public PacienteService(PacientesRepository pacientesRepository) {
        this.pacientesRepository = pacientesRepository;
    }

    public List<PacienteEntity> listarPaciente() {
        return pacientesRepository.findAll();
    }

    public PacienteEntity crearPaciente(PacienteDTO pacienteDTO) {
        PacienteEntity nuevo = PacienteEntity.builder()
                .nombrePaciente(pacienteDTO.getNombrePaciente())
                .edad(pacienteDTO.getEdad())
                .historial(pacienteDTO.getHistorial())
                .tratamiento(pacienteDTO.getTratamiento())
                .fechaRegistro(pacienteDTO.getFechaRegistro())
                .build();

        return pacientesRepository.save(nuevo);
    }
}


