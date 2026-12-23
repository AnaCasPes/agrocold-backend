package com.hortofruticola.backend;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import jakarta.persistence.*;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class Parcela {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre, tratamientos;
    @ManyToOne
    private Finca finca;

    String resumen() {
        return finca.resumen() + "\nParcela: " + nombre + "\nTratamientos: " + tratamientos;
    }
}