package com.docpro.model;

import jakarta.persistence.*;

@Entity
public class Receta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicamento;
    private String dosis;
    private String indicaciones;

    // Relación con Paciente
    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    // Relación con Medico
    @ManyToOne
    @JoinColumn(name = "medico_id")
    private Medico medico;

    public Receta() {}

    public Receta(String medicamento, String dosis, String indicaciones, Paciente paciente, Medico medico) {
        this.medicamento = medicamento;
        this.dosis = dosis;
        this.indicaciones = indicaciones;
        this.paciente = paciente;
        this.medico = medico;
    }

    // Getters y Setters
    public Long getId() { return id; }

    public String getMedicamento() { return medicamento; }
    public void setMedicamento(String medicamento) { this.medicamento = medicamento; }

    public String getDosis() { return dosis; }
    public void setDosis(String dosis) { this.dosis = dosis; }

    public String getIndicaciones() { return indicaciones; }
    public void setIndicaciones(String indicaciones) { this.indicaciones = indicaciones; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }
}
