package com.example.projeto.model.dao;

import com.example.projeto.db.DB;
import com.example.projeto.model.dao.impl.AlunoDaoJDBC;
import com.example.projeto.model.dao.impl.TurmaDaoJDBC;

public interface DaoFactory {
    public static TurmaDao createTurmaDao(){
        return new TurmaDaoJDBC(DB.getConnection());
    }
    public static AlunoDao createAlunoDao(){
        return new AlunoDaoJDBC(DB.getConnection());
    }
}
