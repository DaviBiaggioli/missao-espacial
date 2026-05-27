package br.com.fiap.missao_espacial.controller;

import br.com.fiap.missao_espacial.model.RegistroOperacional;
import br.com.fiap.missao_espacial.repository.RegistroOperacionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// INDICA QUE A CLASSE RESPONDE REQUISICOES HTTP (REST)
@RestController
@RequestMapping("/api/registros")
@CrossOrigin(origins = "*") // EXTREMAMENTE IMPORTANTE: PERMITE QUE O APP MOBILE ACESSE A API
public class RegistroOperacionalController {

    @Autowired
    private RegistroOperacionalRepository repository;

    // ENDPOINT GET - RETORNA TODOS OS REGISTROS DO BANCO
    @GetMapping
    public ResponseEntity<List<RegistroOperacional>> listarTodos() {
        List<RegistroOperacional> registros = repository.findAll();
        return ResponseEntity.ok(registros);
    }

    // ENDPOINT POST - RECEBE OS DADOS DO MOBILE E SALVA NO BANCO
    @PostMapping
    public ResponseEntity<RegistroOperacional> cadastrar(@RequestBody RegistroOperacional registro) {
        RegistroOperacional novoRegistro = repository.save(registro);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoRegistro);
    }
}