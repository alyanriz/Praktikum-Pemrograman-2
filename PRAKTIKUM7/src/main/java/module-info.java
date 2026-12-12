module com.example.praktikum7 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.praktikum7 to javafx.fxml;
    exports com.example.praktikum7;
}