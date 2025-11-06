package com.paciente.historial.Infraestucture;

import com.paciente.historial.Domain.Model.DTO.PacienteDTO;
import com.paciente.historial.Domain.Model.Entity.PacienteEntity;
import com.paciente.historial.Domain.Service.PacienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacientesController {

    private final PacienteService pacienteService;

    public PacientesController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }
    @GetMapping
    public ResponseEntity<List<PacienteEntity>> listarPacientes() {
        List<PacienteEntity> pacientes = pacienteService.listarPaciente();
        return ResponseEntity.ok(pacientes);
    }

    @PostMapping
    public ResponseEntity<PacienteEntity> crearPaciente(@RequestBody PacienteDTO pacienteDTO) {
        PacienteEntity creado = pacienteService.crearPaciente(pacienteDTO);
        return ResponseEntity.ok(creado);
    }
}


