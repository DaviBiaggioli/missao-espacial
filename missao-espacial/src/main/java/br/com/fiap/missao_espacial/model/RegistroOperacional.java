package br.com.fiap.missao_espacial.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

// DEFINE A CLASSE COMO ENTIDADE DO BANCO DE DADOS
@Data
@Entity
@Table(name = "tb_registros_operacionais")
public class RegistroOperacional {

    // CHAVE PRIMARIA COM GERACAO AUTOMATICA
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // IDENTIFICA O SENSOR OU MODULO COMPUTACIONAL
    @Column(nullable = false)
    private String nomeSensor;

    // DESCREVE O EVENTO OU LEITURA ATUAL
    @Column(nullable = false)
    private String detalhesOperacionais;

    // VERDADEIRO SE FOR UM ALERTA CRITICO
    @Column(nullable = false)
    private Boolean alertaCritico;

    // REGISTRA O MOMENTO EXATO DA OCORRENCIA
    @Column(nullable = false, updatable = false)
    private LocalDateTime dataRegistro;

    // DEFINE A DATA ATUAL ANTES DE SALVAR NO BANCO
    @PrePersist
    protected void onCreate() {
        dataRegistro = LocalDateTime.now();
    }
}