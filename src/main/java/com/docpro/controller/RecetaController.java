package com.docpro.controller;

import com.docpro.model.Receta;
import com.docpro.service.RecetaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recetas")
public class RecetaController {

    private final RecetaService recetaService;

    public RecetaController(RecetaService recetaService) {
        this.recetaService = recetaService;
    }

    // Crear una receta (POST)
    @PostMapping
    public Receta crearReceta(@RequestBody Receta receta) {
        return recetaService.guardarReceta(receta);
    }

    // Listar todas las recetas (GET)
    @GetMapping
    public List<Receta> listarRecetas() {
        return recetaService.listarRecetas();
    }

    // Buscar receta por ID (GET)
    @GetMapping("/{id}")
    public Receta obtenerReceta(@PathVariable Long id) {
        return recetaService.buscarPorId(id);
    }

    // Eliminar receta por ID (DELETE)
    @DeleteMapping("/{id}")
    public void eliminarReceta(@PathVariable Long id) {
        recetaService.eliminarReceta(id);
    }



}
