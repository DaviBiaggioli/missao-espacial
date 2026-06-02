package br.com.fiap.missao_espacial.repository;

import br.com.fiap.missao_espacial.model.SistemaMonitorado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SistemaMonitoradoRepository extends JpaRepository<SistemaMonitorado, Long> {
}