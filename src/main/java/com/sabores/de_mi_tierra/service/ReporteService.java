package com.sabores.de_mi_tierra.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.sabores.de_mi_tierra.entity.Reserva;
import com.sabores.de_mi_tierra.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ReporteService {

    @Autowired
    private ReservaRepository reservaRepository;

    public byte[] exportarReportePdf() {
        List<Reserva> reservas = reservaRepository.findAll();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4);

        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph titulo = new Paragraph("Reporte de Reservas y Atenciones", fontTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);

            PdfPTable table = new PdfPTable(6);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1.5f, 2.5f, 2.0f, 1.5f, 2.0f, 2.5f});

            // Cabeceras
            String[] headers = {"Fecha", "Cliente", "Estado", "Personas", "Tipo", "Trabajador"};
            for (String header : headers) {
                PdfPCell cell = new PdfPCell();
                cell.setPadding(5);
                cell.setPhrase(new Phrase(header, FontFactory.getFont(FontFactory.HELVETICA_BOLD)));
                table.addCell(cell);
            }

            // Datos
            for (Reserva r : reservas) {
                table.addCell(r.getFecha());
                
                String nombreCliente = r.getUsuario() != null ? r.getUsuario().getNombre() : "N/A";
                table.addCell(nombreCliente);
                
                table.addCell(r.getEstado());
                table.addCell(String.valueOf(r.getPersonas()));
                
                String tipo = (r.getUsuario() != null && r.getUsuario().getTipoUsuario() != null) 
                        ? r.getUsuario().getTipoUsuario().name() : "PERSONA";
                table.addCell(tipo);

                String trabajador = r.getTrabajador() != null ? r.getTrabajador().getNombre() : "Sin asignar";
                table.addCell(trabajador);
            }

            document.add(table);
            document.close();
            
        } catch (DocumentException e) {
            e.printStackTrace();
        }

        return baos.toByteArray();
    }
}
