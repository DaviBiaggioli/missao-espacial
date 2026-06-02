package br.com.fiap.missao_espacial.controller;

import br.com.fiap.missao_espacial.model.RegistroOperacional;
import br.com.fiap.missao_espacial.repository.RegistroOperacionalRepository;
import br.com.fiap.missao_espacial.repository.SensorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/registros")
@CrossOrigin(origins = "*")
public class RegistroOperacionalController {

    @Autowired
    private RegistroOperacionalRepository repository;

    @Autowired
    private SensorRepository sensorRepository;

    // READ (GET)
    @GetMapping
    public ResponseEntity<List<RegistroOperacional>> listarTodos() {
        return ResponseEntity.ok(repository.findAll());
    }

    // CREATE (POST)
    @PostMapping
    public ResponseEntity<RegistroOperacional> cadastrar(@RequestBody RegistroOperacional registro) {
        System.out.println("=== RECEBENDO POST DO MOBILE ===");

        // Verifica se o JSON do mobile quebrou e chegou sem sensor
        if (registro.getSensor() == null || registro.getSensor().getId() == null) {
            System.out.println("ERRO 400: O aplicativo não enviou o objeto 'sensor' ou o 'id' do sensor está nulo.");
            return ResponseEntity.badRequest().build();
        }

        System.out.println("Aplicativo enviou o Sensor ID: " + registro.getSensor().getId());

        // Verifica se o ID enviado realmente existe no banco
        var sensorOpt = sensorRepository.findById(registro.getSensor().getId());
        if (sensorOpt.isEmpty()) {
            System.out.println("ERRO 400: O banco de dados recusou porque o Sensor ID " + registro.getSensor().getId() + " não existe!");
            return ResponseEntity.badRequest().build();
        }

        registro.setSensor(sensorOpt.get());
        RegistroOperacional novoRegistro = repository.save(registro);

        System.out.println("SUCESSO: Leitura gravada com ID " + novoRegistro.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(novoRegistro);
    }

    // UPDATE (PUT) - Para editar uma leitura via Modal
    @PutMapping("/{id}")
    public ResponseEntity<RegistroOperacional> atualizar(@PathVariable Long id, @RequestBody RegistroOperacional registroAtualizado) {
        Optional<RegistroOperacional> registroExistente = repository.findById(id);

        if (registroExistente.isPresent()) {
            RegistroOperacional registro = registroExistente.get();
            registro.setDetalhesOperacionais(registroAtualizado.getDetalhesOperacionais());
            registro.setAlertaCritico(registroAtualizado.getAlertaCritico());

            // Permite trocar o sensor caso tenha sido enviado um novo ID válido
            if (registroAtualizado.getSensor() != null && registroAtualizado.getSensor().getId() != null) {
                sensorRepository.findById(registroAtualizado.getSensor().getId()).ifPresent(registro::setSensor);
            }

            return ResponseEntity.ok(repository.save(registro));
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE - Para apagar uma leitura via Modal
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}