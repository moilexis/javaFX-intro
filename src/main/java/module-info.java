module com.example.premierprojet {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.desktop;

    opens com.example.premierprojet to javafx.fxml;
    exports com.example.premierprojet;
    exports vue;
}