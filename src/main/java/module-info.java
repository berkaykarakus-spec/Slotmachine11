module com.example.slotmachine {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.slotmachine to javafx.fxml;
    exports com.example.slotmachine;
}