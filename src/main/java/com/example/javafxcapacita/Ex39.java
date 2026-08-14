package com.example.javafxcapacita;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Ex39 extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Principais componentes");

        VBox layout = new VBox(10);
        Scene scene = new Scene(layout, 400, 300);

        primaryStage.setScene(scene);

        Label msg = new Label("Bem-vindo ao sistema!");

        TextField nomeField = new TextField();
        nomeField.setPromptText("Digite seu nome");

        CheckBox opc1 = new CheckBox("Aceito os termos.");
        CheckBox opc2 = new CheckBox("Receber notificações no E-mail.");

        Label genderLabel = new Label("Gênero");
        ToggleGroup gender = new ToggleGroup();
        RadioButton r1 = new RadioButton("Masculino");
        RadioButton r2 = new RadioButton("Femenino");
        r1.setToggleGroup(gender);
        r2.setToggleGroup(gender);

        Label opcaoLabel = new Label("Escolha uma opção");
        ComboBox<String> opcoes = new ComboBox<>();
        opcoes.getItems().addAll("Opção 1", "Opção 2", "Opção 3");
        opcoes.setPromptText("Selecione...");

        Button botaoEnviar = new Button("Enviar");
        botaoEnviar.setOnAction(e -> {
            RadioButton selecionado = (RadioButton) gender.getSelectedToggle();

            String genero = selecionado != null ? selecionado.getText() : "Não selecionado";

            String termos = opc1.isSelected() ? "Sim" : "Não";
            String email = opc2.isSelected() ? "Sim" : "Não";

            System.out.println("Enviando\n" +
                    "Nome: " + nomeField.getText() + "\n"
            +       "Gênero: " + genero + "\n"
            +       "Opção: " + opcoes.getSelectionModel().getSelectedItem() + "\n"
            +       "Termos: " + termos + "\n"
            +       "Email: " + email);

        });

        TextField campoTexto = new TextField();
        campoTexto.setPromptText("Digite algo");
        campoTexto.setOnKeyReleased(e -> {
            System.out.println("Texto atualizado: " + campoTexto.getText());
        });

        layout.getChildren().addAll(msg, nomeField, opc1, opc2, genderLabel, r1, r2, opcaoLabel, opcoes, botaoEnviar);

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
