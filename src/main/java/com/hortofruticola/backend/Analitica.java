package com.hortofruticola.backend;


import com.fasterxml.jackson.annotation.JsonAutoDetect;
import jakarta.persistence.*;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class Analitica {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long loteId;
    private double brix, acidez, firmeza;

    String resumen() {
        return "Brix: " + brix + "\nAcidez: " + acidez + "\nFirmeza: " + firmeza;
    }
}