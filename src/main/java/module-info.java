module com.laibrary {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.laibrary.application to javafx.fxml;
    exports com.laibrary.application;
    opens com.laibrary.controller to javafx.fxml;
    exports com.laibrary.controller;
}