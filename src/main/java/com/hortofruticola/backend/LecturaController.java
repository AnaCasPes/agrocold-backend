package com.hortofruticola.backend;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lecturas")
public class LecturaController {
    private final LecturaService service;

    public LecturaController(LecturaService service) {
        this.service = service;
    }

    @PostMapping
    public Lectura crear(@RequestBody Lectura lectura) {
        return service.registrar(lectura);
    }
}