module com.example.projeto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.projeto to javafx.fxml;
    exports com.example.projeto;
    exports com.example.projeto.controller;
    opens com.example.projeto.controller to javafx.fxml;
}