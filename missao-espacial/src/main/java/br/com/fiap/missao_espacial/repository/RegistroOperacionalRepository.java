package br.com.fiap.missao_espacial.repository;

import br.com.fiap.missao_espacial.model.RegistroOperacional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// INTERFACE HERDA METODOS PRONTOS DE SALVAR, DELETAR E BUSCAR DO JPA
@Repository
public interface RegistroOperacionalRepository extends JpaRepository<RegistroOperacional, Long> {
}