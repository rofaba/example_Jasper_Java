package org.example.hellojasper;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

import java.util.HashMap;

public class ReportService {
    public ReportService() {
    }

    public void showReport() throws JRException {
        var parametros = new HashMap<String, Object>();
        parametros.put("Title", "Informe de Videojuegos");

        var conexion = ConnectionManager.getConnection();
        String archivo = "informeVD.jasper";

        try {
            JasperPrint jasperPrint = JasperFillManager.fillReport(archivo, parametros,conexion);
            JasperViewer.viewReport(jasperPrint, false);
            JasperExportManager.exportReportToPdf(jasperPrint);

        } catch (JRException e) {
            throw new RuntimeException(e);
        }

    }
    public void generatePDF() {
        var parametros = new HashMap<String, Object>();
        parametros.put("title", "platform");

        var conexion = ConnectionManager.getConnection();
        String archivo = "informeVD.jasper";

        try {
            JasperPrint jasperPrint = JasperFillManager.fillReport(archivo, parametros,conexion);
            JasperExportManager.exportReportToPdfFile(jasperPrint, "informe_videojuegos.pdf");
        } catch (JRException e) {
            throw new RuntimeException(e);
        }
    }
}
