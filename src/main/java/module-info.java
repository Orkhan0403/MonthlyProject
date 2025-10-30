module com.example.monthlyproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.monthlyproject to javafx.fxml;
    exports com.example.monthlyproject;
}