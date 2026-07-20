module com.example.crudproductosjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;


    opens com.example.crudproductosjavafx to javafx.fxml;
    exports com.example.crudproductosjavafx;
}