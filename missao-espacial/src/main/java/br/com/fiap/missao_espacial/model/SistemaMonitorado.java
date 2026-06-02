package br.com.fiap.missao_espacial.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_sistemas_monitorados")
public class SistemaMonitorado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomeSistema;

    @Column(nullable = false)
    private String responsavel;

    // --- GETTERS E SETTERS MANUAIS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeSistema() { return nomeSistema; }
    public void setNomeSistema(String nomeSistema) { this.nomeSistema = nomeSistema; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
}