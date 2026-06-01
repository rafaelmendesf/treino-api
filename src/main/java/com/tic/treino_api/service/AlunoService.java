package com.tic.treino_api.service;

import com.tic.treino_api.model.Aluno;
import com.tic.treino_api.repository.AlunoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    private AlunoRepository repo;

    public AlunoService(AlunoRepository repo) {
        this.repo = repo;
    }

    public List<Aluno> listar() {
        return repo.findAll();
    }

    public Optional<Aluno> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public Aluno salvar(Aluno aluno) {
        return repo.save(aluno);
    }

    public boolean remover(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public Aluno atualizar(Long id, Aluno atualizado) {
        if (repo.existsById(id)) {
            atualizado.setId(id);
            return repo.save(atualizado);
        }
        return null;
    }
}