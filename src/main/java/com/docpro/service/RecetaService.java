package com.docpro.service;

import com.docpro.model.Receta;
import com.docpro.repository.RecetaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecetaService {

    private final RecetaRepository recetaRepository;

    public RecetaService(RecetaRepository recetaRepository) {
        this.recetaRepository = recetaRepository;
    }

    public Receta guardarReceta(Receta receta) {
        return recetaRepository.save(receta);
    }

    public List<Receta> listarRecetas() {
        return recetaRepository.findAll();
    }

    public Receta buscarPorId(Long id) {
        return recetaRepository.findById(id).orElse(null);
    }

    public void eliminarReceta(Long id) {
        recetaRepository.deleteById(id);
    }
}
