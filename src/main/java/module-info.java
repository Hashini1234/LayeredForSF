module org.example.sflayered {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires static lombok;


    opens org.example.sflayered to javafx.fxml;
    exports org.example.sflayered;
}