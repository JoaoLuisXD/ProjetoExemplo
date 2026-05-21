package com.example.projeto.controller;

import com.example.projeto.model.dao.DaoFactory;
import com.example.projeto.model.entities.Turma;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class CadastrarTurmaController {

    @FXML
    private TextField nomeTurma;

    @FXML
    protected void onCadastrarTurmaClicked(){
        Turma t = new Turma(nomeTurma.getText());
        DaoFactory.createTurmaDao().insert(t);
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.show();
        alerta.setTitle("Cadastro");
        alerta.setContentText("Cadastro com Sucesso!");
        nomeTurma.setText("");
    }
}
