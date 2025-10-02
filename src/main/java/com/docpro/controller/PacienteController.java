package com.docpro.controller;

import com.docpro.model.Paciente;
import com.docpro.service.PacienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController (PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

@PostMapping
    public Paciente crearPaciente(@RequestBody Paciente paciente) {
        return pacienteService.guardarPaciente(paciente);
    }

    @GetMapping

    public List<Paciente> listarPacientes() {
        return pacienteService.listarPacientes();
    }

    @GetMapping("/{id}")
    public Paciente obtenerPaciente(@PathVariable Long id) {
        return pacienteService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarPaciente(@PathVariable Long id) {
        pacienteService.eliminarPaciente(id);
    }

    // Actualizar un paciente existente (PUT)
    @PutMapping("/{id}")
    public Paciente actualizarPaciente(@PathVariable Long id, @RequestBody Paciente paciente) {
        Paciente existente = pacienteService.buscarPorId(id);
        if (existente != null) {
            existente.setNombre(paciente.getNombre());
            existente.setDocumento(paciente.getDocumento());
            existente.setTelefono(paciente.getTelefono());
            existente.setCorreo(paciente.getCorreo());
            return pacienteService.guardarPaciente(existente);
        }
        return null;
    }


}
