package com.example.projeto.model.dao.impl;

import com.example.projeto.db.DB;
import com.example.projeto.model.dao.TurmaDao;
import com.example.projeto.model.entities.Turma;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TurmaDaoJDBC implements TurmaDao {
    private Connection conn;

    public TurmaDaoJDBC(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Turma t) {
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            st = conn.prepareStatement("INSERT INTO turma(nome) VALUES(?)", Statement.RETURN_GENERATED_KEYS);
            st.setString(1, t.getNome());
            int linhas = st.executeUpdate();

            if(linhas != 0){
                rs = st.getGeneratedKeys();

                if(rs.next()){
                    t.setId_turma(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            DB.closeResultSet(rs);
            DB.closeStatement(st);
        }
    }

    @Override
    public void update(Turma t) {
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement(
                    "UPDATE aluno SET nome=? WHERE id_turma=?"
            );

            st.setString(1, t.getNome());
            st.executeUpdate();

        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        finally {
            DB.closeStatement(st);
        }
    }

    @Override
    public void deleteByID(Integer id) {
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement("DELETE FROM turma WHERE id = ?");
            st.setInt(1, id);
            st.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            DB.closeStatement(st);
        }
    }

    @Override
    public Turma findByID(Integer id) {
        PreparedStatement st = null;// faz injeção sql quando tem algo junto para "pesquisar"
        ResultSet rs = null;// recebe oq vem do banco
        try {
            st = conn.prepareStatement("select * from turma where id_turma =?");
            st.setInt(1,id);
            rs = st.executeQuery();// se guardar em alguma variavel vai retornar quantas linhas foram modificadas
            if(rs.next()){
                return new Turma(rs.getInt("id_turma"),rs.getString("nome"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            DB.closeResultSet(rs);
            DB.closeStatement(st);
        }
        return null;
    }

    @Override
    public List<Turma> findAll() {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement("SELECT * FROM turma");

            rs = st.executeQuery();
            List<Turma> lista = new ArrayList<>();

            while (rs.next()){
                lista.add(new Turma(rs.getInt("id_turma"), rs.getString("nome")));
            }
            return lista;
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
        finally {
            DB.closeResultSet(rs);
            DB.closeStatement(st);
        }
    }
}

