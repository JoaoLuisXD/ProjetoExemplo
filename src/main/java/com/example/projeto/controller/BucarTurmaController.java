package com.example.projeto.controller;

import com.example.projeto.model.dao.DaoFactory;
import com.example.projeto.model.entities.Turma;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class BucarTurmaController {
    @FXML
    private TextField codigoTurma;

    @FXML
    private Label nomeTurma;

    @FXML
    public void onBuscarClicked(){
        Integer id = Integer.parseInt(codigoTurma.getText());
        Turma turma = DaoFactory.createTurmaDao().findByID(id);

        nomeTurma.setText(turma.getNome());
    }

    @FXML
    public void onDeletarClicked(){
        Integer id = Integer.parseInt(codigoTurma.getText());
        DaoFactory.createTurmaDao().deleteByID(id);
    }
}
