package com.example.projeto.model.dao;

import com.example.projeto.model.entities.Aluno;
import com.example.projeto.model.entities.Turma;

import java.util.List;

public interface AlunoDao {
    void inserir(Aluno a);
    void atualizar(Aluno a);
    void deletar(int matricula);
    Aluno buscarPorMatricula(int matricula);
    List<Aluno> buscarTodos();
    List<Aluno> buscarPorTurma(Turma t);
}
