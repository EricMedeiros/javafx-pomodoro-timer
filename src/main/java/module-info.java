module org.example.timer {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.desktop;

    opens org.example.timer to javafx.fxml;
    exports org.example.timer;
}