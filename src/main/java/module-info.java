module com.seu.embarkinginfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;


    opens com.seu.embarkinginfx to javafx.fxml;
    exports com.seu.embarkinginfx;

    opens com.seu.embarkinginfx.Controller to javafx.fxml;
    exports com.seu.embarkinginfx.Controller;

    opens com.seu.embarkinginfx.models to javafx.fxml;
    exports com.seu.embarkinginfx.models;
}