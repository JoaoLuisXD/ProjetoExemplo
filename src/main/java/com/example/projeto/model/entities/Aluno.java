package com.example.projeto.model.entities;

import java.time.LocalDate;

public class Aluno {
    private int matricula;
    private String nome;
    private LocalDate dataNascimento;
    private byte[] foto;
    private Turma turma;

    public Aluno(String nome) {
        this.nome = nome;
    }
    public Aluno(){

    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public byte[] getFoto() {
        return foto;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setFoto(byte[] foto) {
        this.foto = foto;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }
}

