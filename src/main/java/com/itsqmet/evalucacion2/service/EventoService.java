package com.itsqmet.evalucacion2.service;

import com.itsqmet.evalucacion2.model.Evento;
import com.itsqmet.evalucacion2.repository.EventoRepository;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    public byte[] generarReportePDF() throws IOException {
        List<Evento> eventos = eventoRepository.findAll();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            document.add(new Paragraph("Reporte de Eventos"));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(4);
            table.addCell("Nombre");
            table.addCell("Tipo");
            table.addCell("Fecha");
            table.addCell("Ponente");

            for (Evento ev : eventos) {
                table.addCell(ev.getNombre());
                table.addCell(ev.getTipo());
                table.addCell(ev.getFecha().toString());
                table.addCell(ev.getPonente() != null ? ev.getPonente().getNombre() : "Sin ponente");
            }

            document.add(table);
            document.close();
        } catch (DocumentException e) {
            throw new IOException(e);
        }

        return baos.toByteArray();
    }
}


