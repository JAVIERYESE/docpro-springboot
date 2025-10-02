package com.docpro.service;

import com.docpro.model.HistorialMedico;
import com.docpro.repository.HistorialMedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class HistorialMedicoService {

    private final HistorialMedicoRepository historialMedicoRepository;

    @Autowired
    public HistorialMedicoService(HistorialMedicoRepository historialMedicoRepository) {
        this.historialMedicoRepository = historialMedicoRepository;
    }

    public HistorialMedico guardarHistorial(HistorialMedico historial) {
        return historialMedicoRepository.save(historial);
    }

    public List<HistorialMedico> listarHistoriales() {
        return historialMedicoRepository.findAll();
    }

    public HistorialMedico buscarPorId(Long id) {
        Optional<HistorialMedico> historial = historialMedicoRepository.findById(id);
        return historial.orElse(null);
    }

    public void eliminarHistorial(Long id) {
        historialMedicoRepository.deleteById(id);
    }
}