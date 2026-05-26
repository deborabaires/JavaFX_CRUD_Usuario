package com.template;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MainController
{
    @FXML private Button btnSalvar;
    @FXML private TextField txtId;
    @FXML private TableView<UsuarioDTO> tblUsuario;
    @FXML private TableColumn<UsuarioDTO,Integer> colId;
    @FXML private TableColumn<UsuarioDTO,String> colNome;

    @FXML
    private void initialize()
    {
        System.out.println("FXML loaded successfully!");
    }
}