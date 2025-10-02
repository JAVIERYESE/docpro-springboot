package com.docpro.controller;

import com.docpro.model.HistorialMedico;
import com.docpro.service.HistorialMedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/historiales")
public class HistorialMedicoController {

    private final HistorialMedicoService historialService;

    @Autowired
    public HistorialMedicoController(HistorialMedicoService historialService) {
        this.historialService = historialService;
    }

    // Crear un historial médico
    @PostMapping
    public HistorialMedico crearHistorial(@RequestBody HistorialMedico historial) {
        return historialService.guardarHistorial(historial);
    }

    // Listar todos los historiales
    @GetMapping
    public List<HistorialMedico> listarHistoriales() {
        return historialService.listarHistoriales();
    }

    // Buscar historial por ID
    @GetMapping("/{id}")
    public HistorialMedico obtenerHistorial(@PathVariable Long id) {
        return historialService.buscarPorId(id);
    }

    // Eliminar historial por ID
    @DeleteMapping("/{id}")
    public void eliminarHistorial(@PathVariable Long id) {
        historialService.eliminarHistorial(id);
    }

    // Actualizar historial médico (PUT)
    @PutMapping("/{id}")
    public HistorialMedico actualizarHistorial(@PathVariable Long id, @RequestBody HistorialMedico historial) {
        HistorialMedico existente = historialService.buscarPorId(id);
        if (existente != null) {
            existente.setDescripcion(historial.getDescripcion());
            existente.setFecha(historial.getFecha());
            return historialService.guardarHistorial(existente);
        }
        return null;
    }
}