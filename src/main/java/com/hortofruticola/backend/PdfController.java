package com.hortofruticola.backend;


import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import java.io.ByteArrayOutputStream;
import java.util.stream.Collectors;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lotes/{id}")
public class PdfController {
    private final LoteRepository lotes;
    private final AnaliticaRepository analiticas;

    public PdfController(LoteRepository l, AnaliticaRepository a) {
        lotes = l;
        analiticas = a;
    }

    @GetMapping("/parcela/pdf")
    public ResponseEntity<byte[]> parcela(@PathVariable Long id) {
        String texto = lotes.findById(id).orElseThrow().resumenParcela();
        return pdf("parcela.pdf", "Información de la parcela", texto);
    }

    @GetMapping("/analiticas/pdf")
    public ResponseEntity<byte[]> calidad(@PathVariable Long id) {
        String texto = analiticas.findByLoteId(id).stream()
                .map(Analitica::resumen)
                .collect(Collectors.joining("\n\n"));
        return pdf("calidad.pdf", "Resultados de calidad", texto);
    }

    private ResponseEntity<byte[]> pdf(String archivo, String titulo, String texto) {
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        Document doc = new Document();
        PdfWriter.getInstance(doc, salida);
        doc.open();
        doc.add(new Paragraph(titulo));
        doc.add(new Paragraph(texto));
        doc.close();
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + archivo)
                .body(salida.toByteArray());
    }
}