package com.hortofruticola.backend;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LoteController {
    private final LoteRepository lotes;
    private final AnaliticaRepository analiticas;

    public LoteController(LoteRepository l, AnaliticaRepository a) {
        lotes = l;
        analiticas = a;
    }

    @GetMapping("/lotes/codigo/{codigo}")
    public ResponseEntity<Lote> porCodigo(@PathVariable String codigo) {
        return ResponseEntity.of(lotes.findByCodigo(codigo));
    }

    @GetMapping("/camaras/{id}/lotes")
    public List<Lote> porCamara(@PathVariable Long id) {
        return lotes.findByCamaraId(id);
    }

    @GetMapping("/lotes/{id}/analiticas")
    public List<Analitica> calidad(@PathVariable Long id) {
        return analiticas.findByLoteId(id);
    }
}