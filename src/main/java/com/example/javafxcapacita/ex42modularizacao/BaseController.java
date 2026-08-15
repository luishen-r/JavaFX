package com.example.javafxcapacita.ex42modularizacao;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

public class BaseController {
    @FXML
    private BorderPane painelBase;

    @FXML
    public void initialize(){
        MenuController.setBaseController(this);
    }

    public void setarConteudoCentral(Parent conteudo) {
        painelBase.setCenter(conteudo);
    }
}
