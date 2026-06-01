package com.tic.treino_api.controller;

import com.tic.treino_api.model.Aluno;
import com.tic.treino_api.service.AlunoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Aluno>> listar() {
        List<Aluno> lista = service.listar();
        if (!lista.isEmpty()) return ResponseEntity.ok(lista);
        return ResponseEntity.noContent().build(); // 204
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Aluno>> buscarPorId(@PathVariable Long id) {
        Optional<Aluno> aluno = service.buscarPorId(id);
        if (aluno.isPresent()) return ResponseEntity.ok(aluno);
        return ResponseEntity.notFound().build(); // 404
    }

    @PostMapping
    public ResponseEntity<Aluno> salvar(@RequestBody Aluno aluno) {
        Aluno novo = service.salvar(aluno);
        URI uri = URI.create("/alunos/" + novo.getId());
        return ResponseEntity.created(uri).body(novo); // 201
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (service.remover(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build(); // 404
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Aluno> atualizar(@PathVariable Long id,
                                           @RequestBody Aluno atualizado) {
        Aluno resposta = service.atualizar(id, atualizado);
        if (resposta == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(resposta); // 200
    }
}