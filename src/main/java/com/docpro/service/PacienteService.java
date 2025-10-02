package com.docpro.service;

import com.docpro.model.Paciente;
import com.docpro.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PacienteService {
    private final PacienteRepository pacienteRepository;

    public PacienteService (PacienteRepository  pacienteRepository){
        this.pacienteRepository = pacienteRepository;
    }

    public Paciente guardarPaciente(Paciente paciente){
        return pacienteRepository.save(paciente);
    }

    public List<Paciente> listarPacientes (){
        return pacienteRepository.findAll();
    }

    public Paciente buscarPorId(Long id){
        return pacienteRepository.findById(id).orElse(null);
    }

    public void eliminarPaciente(Long id){
        pacienteRepository.deleteById(id);
    }
}

