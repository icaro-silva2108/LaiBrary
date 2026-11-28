module com.laibrary {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.laibrary to javafx.fxml;
    exports com.laibrary;
}