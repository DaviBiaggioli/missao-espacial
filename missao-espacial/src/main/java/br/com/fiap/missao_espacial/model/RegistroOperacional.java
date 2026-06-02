package br.com.fiap.missao_espacial.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_registros_operacionais")
public class RegistroOperacional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String detalhesOperacionais;

    @Column(nullable = false)
    private Boolean alertaCritico;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dataRegistro;

    @ManyToOne
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;

    @PrePersist
    protected void onCreate() {
        dataRegistro = LocalDateTime.now();
    }

    // --- GETTERS E SETTERS MANUAIS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDetalhesOperacionais() { return detalhesOperacionais; }
    public void setDetalhesOperacionais(String detalhesOperacionais) { this.detalhesOperacionais = detalhesOperacionais; }

    public Boolean getAlertaCritico() { return alertaCritico; }
    public void setAlertaCritico(Boolean alertaCritico) { this.alertaCritico = alertaCritico; }

    public LocalDateTime getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(LocalDateTime dataRegistro) { this.dataRegistro = dataRegistro; }

    public Sensor getSensor() { return sensor; }
    public void setSensor(Sensor sensor) { this.sensor = sensor; }
}