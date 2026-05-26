package com.template;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class MainController
{
    @FXML private Button btnSalvar;
    @FXML private Button btnDeletar;
    @FXML private Button btnLimpar;
    @FXML private TextField txtId;
    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private TableView<UsuarioDTO> tblUsuario;
    @FXML private TableColumn<UsuarioDTO,Integer> colId;
    @FXML private TableColumn<UsuarioDTO,String> colNome;
    @FXML private TableColumn<UsuarioDTO,String> colEmail;

    @FXML
    private void carregarUsuarios(){
        UsuarioDAO objUsuarioDAO = new UsuarioDAO();
        ArrayList<UsuarioDTO> listaUsuarios = objUsuarioDAO.listarUsuarios();
        tblUsuario.setItems(FXCollections.observableArrayList(listaUsuarios));
    }

    @FXML
    private void btnSalvarAction(ActionEvent event){
        int id = Integer.parseInt(txtId.getText());
        String nome = txtNome.getText();
    }

    @FXML
    private void btnLimparAction(ActionEvent event){
        txtId.clear();
        txtNome.clear();
        txtEmail.clear();
    }

    @FXML
    private void initialize()
    {
        System.out.println("FXML loaded successfully!");
    }
}