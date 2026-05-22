package com.example.projeto.model.dao.impl;


import com.example.projeto.db.DB;
import com.example.projeto.model.dao.AlunoDao;
import com.example.projeto.model.entities.Aluno;
import com.example.projeto.model.entities.Turma;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDaoJDBC implements AlunoDao {

    private Connection conn;

    public AlunoDaoJDBC(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void inserir(Aluno a) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement("insert into aluno(nome,data_nascimento,foto,id_turma) values (?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
            st.setString(1, a.getNome());
            st.setDate(2, Date.valueOf(a.getDataNascimento()));
            st.setBytes(3, a.getFoto());
            st.setInt(4, a.getTurma().getId_turma());
            int linhas = st.executeUpdate();
            if (linhas > 0) {
                rs = st.getGeneratedKeys();
                if (rs.next()) {
                    int matricula = rs.getInt(1);
                    a.setMatricula(matricula);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }

    }

    @Override
    public void atualizar(Aluno a) {
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement("update aluno set nome=? where matricula=?");
            st.setString(1, a.getNome());
            st.setInt(2, a.getMatricula());
            st.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DB.closeStatement(st);
        }

    }

    @Override
    public void deletar(int matricula) {
        PreparedStatement st = null;

        try {
            st = conn.prepareStatement("delete from aluno where matricula=?");
            st.setInt(1, matricula);
            st.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DB.closeStatement(st);
        }

    }

    @Override
    public Aluno buscarPorMatricula(int matricula) {
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            st = conn.prepareStatement("select aluno.*,turma.nome as nometurma from aluno join turma on aluno.id_turma=turma.id_turma where matricula=?");
            st.setInt(1, matricula);

            rs = st.executeQuery();
            Aluno a = new Aluno();
            if (rs.next()) {

                a.setMatricula(rs.getInt("matricula"));
                a.setNome(rs.getString("nome"));
                a.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
                a.setFoto(rs.getBytes("foto"));
                Turma t = new Turma();
                t.setId_turma(rs.getInt("id_turma"));
                t.setNome(rs.getString("nometurma"));
                a.setTurma(t);
            }
            return a;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }


    }

    @Override
    public List<Aluno> buscarTodos() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement("select aluno.*, turma.nome as nometurma from aluno join turma on aluno.id_turma=turma.id_turma");
            rs = st.executeQuery();
            List<Aluno> alunos = new ArrayList<>();
            while (rs.next()) {
                Aluno a = new Aluno();
                a.setMatricula(rs.getInt("matricula"));
                a.setNome(rs.getString("nome"));
                a.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
                a.setFoto(rs.getBytes("foto"));
                Turma t = new Turma();
                t.setId_turma(rs.getInt("id_turma"));
                t.setNome(rs.getString("nomeTurma"));
                a.setTurma(t);
                alunos.add(a);
            }
            return alunos;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }

    }

    @Override
    public List<Aluno> buscarPorTurma(Turma t) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT aluno.*,turma.Nome as nomeTurma "
                            + "FROM aluno JOIN turma "
                            + "ON aluno.id_turma = turma.id_turma "
                            + "WHERE id_turma = ? "
                            + "ORDER BY Nome");

            st.setInt(1, t.getId_turma());

            rs = st.executeQuery();

            List<Aluno> alunos = new ArrayList<>();


            while (rs.next()) {

                Aluno a = new Aluno();
                a.setMatricula(rs.getInt("matricula"));
                a.setNome(rs.getString("nome"));
                a.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
                a.setFoto(rs.getBytes("foto"));
                a.setTurma(t);
                alunos.add(a);
            }
            return alunos;
        } catch (SQLException e) {
            e.getMessage();
        } finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }
        return null;
    }
}
