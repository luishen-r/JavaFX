module com.example.javafxcapacita {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafxcapacita to javafx.fxml;
    exports com.example.javafxcapacita;
}