package com.hortofruticola.backend;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class Lote {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo, fruta, variedad;
    private LocalDate fechaRecoleccion;
    private Long camaraId;
    @ManyToOne
    private Parcela parcela;

    String resumenParcela() { return parcela.resumen(); }
}