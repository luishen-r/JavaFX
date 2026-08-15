module com.example.javafxcapacita {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafxcapacita to javafx.fxml;
    opens com.example.javafxcapacita.ex41trocatelas to javafx.fxml;
    opens com.example.javafxcapacita.ex42modularizacao to javafx.fxml;


    exports com.example.javafxcapacita;
    exports com.example.javafxcapacita.ex41trocatelas;
    exports com.example.javafxcapacita.ex42modularizacao;
}