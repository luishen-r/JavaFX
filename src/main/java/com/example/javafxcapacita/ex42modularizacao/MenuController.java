package com.example.javafxcapacita.ex42modularizacao;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.util.Objects;

public class MenuController {
    private static BaseController baseController;

    public static void setBaseController(BaseController controller) {
        baseController = controller;
    }

    @FXML
    public void abrirTelaClientes() {
        try {
            Parent tela = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/javafxcapacita/TelaClientes.fxml")));
            baseController.setarConteudoCentral(tela);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirTelaInicio() {
        try {
            Parent tela = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/javafxcapacita/ConteudoPrincipal.fxml")));
            baseController.setarConteudoCentral(tela);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
