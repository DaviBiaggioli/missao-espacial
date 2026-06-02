package br.com.fiap.missao_espacial.repository;

import br.com.fiap.missao_espacial.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, Long> {
}