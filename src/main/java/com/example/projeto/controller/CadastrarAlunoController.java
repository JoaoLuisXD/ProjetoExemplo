package com.example.projeto.controller;

import com.example.projeto.Application;
import com.example.projeto.model.dao.DaoFactory;
import com.example.projeto.model.entities.Aluno;
import com.example.projeto.model.entities.Turma;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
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

    File file;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        List<Turma> lista_turmas = DaoFactory.createTurmaDao().findAll();
        List<Integer> codigo_turmas = new ArrayList<>();

        for(Turma nome: lista_turmas){
            codigo_turmas.add(nome.getId_turma());
        }

        ObservableList obs = FXCollections.observableArrayList(codigo_turmas);

        turmas.setItems(obs);
    }

    @FXML
    protected void onImageClick(){
        FileChooser fc = new FileChooser();
        file = fc.showOpenDialog(Application.getScene().getWindow());

        if (file != null){
            foto.setImage(new Image(file.toURI().toString()));
        }
    }

    @FXML
    protected void onCadastrarCliked(){
        Aluno a = new Aluno();
        a.setNome(nome.getText());
        a.setDataNascimento(dataNascimento.getValue());
        byte[] arquivo = new byte[0];
        try {
            arquivo = Files.readAllBytes(file.toPath());
        }
        catch (IOException e){
            throw new RuntimeException(e);
        }
        a.setFoto(arquivo);
        Integer codigo = Integer.parseInt(String.valueOf(turmas.getValue()));
        Turma t = DaoFactory.createTurmaDao().findByID(codigo);
        a.setTurma(t);
        DaoFactory.createAlunoDao().inserir(a);
        System.out.println("Aluno cadastrado com sucesso");
    }
}
