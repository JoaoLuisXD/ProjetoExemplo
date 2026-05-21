package com.example.projeto.model.dao;

import com.example.projeto.model.entities.Turma;

import java.util.List;

public interface TurmaDao {
    public void insert(Turma t);
    public void update(Turma t);
    public void deleteByID(Integer id);
    public Turma findByID(Integer id);
    public List<Turma> findAll();
}
