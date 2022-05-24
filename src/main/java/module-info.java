module com.example.projetolpaed2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.projetolpaed2 to javafx.fxml;
    exports com.example.projetolpaed2;
}