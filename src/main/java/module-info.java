module org.example.hellojasper {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires net.sf.jasperreports.core;


    opens org.example.hellojasper to javafx.fxml;
    exports org.example.hellojasper;
}