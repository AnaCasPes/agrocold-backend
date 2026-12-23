package com.hortofruticola.backend;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CamaraController {
    private final CamaraRepository camaras;
    private final LecturaRepository lecturas;
    private final AlertaRepository alertas;

    public CamaraController(CamaraRepository c, LecturaRepository l, AlertaRepository a) {
        camaras = c;
        lecturas = l;
        alertas = a;
    }

    @GetMapping("/camaras")
    public List<Camara> listar() { return camaras.findAll(); }

    @GetMapping("/camaras/{id}/ultima")
    public ResponseEntity<Lectura> ultima(@PathVariable Long id) {
        return ResponseEntity.of(lecturas.findTopByCamaraIdOrderByFechaDesc(id));
    }

    @GetMapping("/camaras/{id}/lecturas")
    public List<Lectura> historial(@PathVariable Long id) {
        return lecturas.findByCamaraIdOrderByFechaAsc(id);
    }

    @GetMapping("/alertas")
    public List<Alerta> verAlertas() { return alertas.findAll(); }
}