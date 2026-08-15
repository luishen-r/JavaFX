package com.example.javafxcapacita;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class Controller {
    @FXML
    private TextField campoNome;

    @FXML
    public void mostrarNome() {
        String nome = campoNome.getText();
        if (nome.equals("")) {
            System.out.println("<Desconhecido>");
        }
        System.out.println("Nome: " + nome);
    }
}
