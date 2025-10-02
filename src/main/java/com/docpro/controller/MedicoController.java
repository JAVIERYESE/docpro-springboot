package com.docpro.controller;

import com.docpro.model.Medico;
import com.docpro.service.MedicoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public Medico crearMedico(@RequestBody Medico medico) {
        return medicoService.guardarMedico(medico);
    }

    @GetMapping
    public List<Medico> listarMedicos() {
        return medicoService.listarMedicos();
    }

    @GetMapping("/{id}")
    public Medico obtenerMedico(@PathVariable Long id) {
        return medicoService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarMedico(@PathVariable Long id) {
        medicoService.eliminarMedico(id);
    }

    // Actualizar médico (PUT)
    @PutMapping("/{id}")
    public Medico actualizarMedico(@PathVariable Long id, @RequestBody Medico medico) {
        Medico existente = medicoService.buscarPorId(id);
        if (existente != null) {
            existente.setNombre(medico.getNombre());
            existente.setEspecialidad(medico.getEspecialidad());
            existente.setTelefono(medico.getTelefono());
            existente.setCorreo(medico.getCorreo());
            return medicoService.guardarMedico(existente);
        }
        return null;
    }

}
