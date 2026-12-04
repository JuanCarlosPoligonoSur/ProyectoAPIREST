module com.mycompany.ada_proyecto2 {
    requires java.sql;
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.ada_proyecto2.controller to javafx.fxml;
    exports com.mycompany.ada_proyecto2;
    exports com.mycompany.ada_proyecto2.controller;
}
