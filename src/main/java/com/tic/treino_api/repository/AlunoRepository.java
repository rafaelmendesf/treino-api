package com.tic.treino_api.repository;

import com.tic.treino_api.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    // Spring Data JPA já oferece: findAll, findById, save, deleteById
    // Você pode adicionar buscas personalizadas:
    List<Aluno> findByNome(String nome);
}