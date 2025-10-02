package com.docpro.controller;

import com.docpro.model.Cita;
import com.docpro.service.CitaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService citaService;

    // Constructor que recibe el servicio
    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    // GET -> listar todas las citas
    @GetMapping
    public List<Cita> listarCitas() {
        return citaService.listarCitas();
    }

    // POST -> crear una nueva cita
    @PostMapping
    public Cita crearCita(@RequestBody Cita cita) {
        return citaService.guardarCita(cita);
    }

    // GET -> buscar una cita por id
    @GetMapping("/{id}")
    public Cita buscarCitaPorId(@PathVariable Long id) {
        return citaService.buscarPorId(id);
    }

    // DELETE -> eliminar una cita por id
    @DeleteMapping("/{id}")
    public void eliminarCita(@PathVariable Long id) {
        citaService.eliminarCita(id);
    }

    // Actualizar cita (PUT)
    @PutMapping("/{id}")
    public Cita actualizarCita(@PathVariable Long id, @RequestBody Cita cita) {
        Cita existente = citaService.buscarPorId(id);
        if (existente != null) {
            existente.setFecha(cita.getFecha());
            existente.setHora(cita.getHora());
            existente.setPaciente(cita.getPaciente());
            existente.setMedico(cita.getMedico());
            return citaService.guardarCita(existente);
        }
        return null;
    }
}
