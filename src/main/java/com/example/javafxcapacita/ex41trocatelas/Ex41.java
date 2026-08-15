package com.example.javafxcapacita.ex41trocatelas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class Ex41 extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(Objects.requireNonNull
                (getClass().getResource("/com/example/javafxcapacita/TelaLogin.fxml")));
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Tela Login");
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
