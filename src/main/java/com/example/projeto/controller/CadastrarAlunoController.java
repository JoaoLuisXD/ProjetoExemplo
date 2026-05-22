package com.example.projeto.controller;

import com.example.projeto.model.dao.DaoFactory;
import com.example.projeto.model.entities.Turma;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class CadastrarAlunoController implements Initializable {
    @FXML
    private TextField nome;

    @FXML
    private DatePicker dataNascimento;

    @FXML
    private ComboBox<Turma> turmas;

    @FXML
    private ImageView foto;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        List<Turma> lista_turmas = DaoFactory.createTurmaDao().findAll();
        List<String> nome_turmas = new ArrayList<>();

        for(Turma nome: lista_turmas){
            nome_turmas.add(nome.getNome());
        }

        ObservableList obs = FXCollections.observableArrayList(nome_turmas);

        turmas.setItems(obs);
    }
}
