package com.example.javafxcapacita;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class Ex40 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(
                Objects.requireNonNull(
                        getClass().getResource("/com/example/javafxcapacita/tela.fxml")
                )
        );
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Exemplo FXML");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
