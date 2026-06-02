package br.com.fiap.missao_espacial.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_sensores")
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomeSensor;

    @ManyToOne
    @JoinColumn(name = "sistema_id", nullable = false)
    private SistemaMonitorado sistemaMonitorado;

    // --- GETTERS E SETTERS MANUAIS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeSensor() { return nomeSensor; }
    public void setNomeSensor(String nomeSensor) { this.nomeSensor = nomeSensor; }

    public SistemaMonitorado getSistemaMonitorado() { return sistemaMonitorado; }
    public void setSistemaMonitorado(SistemaMonitorado sistemaMonitorado) { this.sistemaMonitorado = sistemaMonitorado; }
}