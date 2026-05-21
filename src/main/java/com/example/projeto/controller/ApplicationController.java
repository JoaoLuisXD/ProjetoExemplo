package com.example.projeto.controller;

import com.example.projeto.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ResourceBundle;

public class ApplicationController {
    @FXML
    protected void onBuscarTurmaClick(){
        Application.criarTela("buscar-turma-view.fxml");
    }

    @FXML
    protected void onCadastrarTurmaClick(){
        Application.criarTela("cadastrar-turma-view.fxml");
    }
}
