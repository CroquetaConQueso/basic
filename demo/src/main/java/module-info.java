module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;

    opens com.example.layout.dto to com.fasterxml.jackson.databind;
    opens com.example.app to javafx.fxml;
    
    exports com.example.app;
}