package org.example.hellojasper;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import net.sf.jasperreports.engine.JRException;

public class HelloController {

    private ReportService rs = new ReportService();
    @FXML
    private Label welcomeText;

    @FXML
    protected void onVerInforme() throws JRException {
        rs.showReport();
    }
    @FXML
    protected void onDescargarPDF() {
        rs.generatePDF();
    }
}
