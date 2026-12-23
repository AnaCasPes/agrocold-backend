package com.hortofruticola.backend;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Alerta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long camaraId;
    private String tipo;
    private double valor;
    private Instant fecha;
    private boolean resuelta;

    protected Alerta() {}

    public Alerta(Long camaraId, String tipo, double valor) {
        this.camaraId = camaraId;
        this.tipo = tipo;
        this.valor = valor;
        this.fecha = Instant.now();
    }
    public Long getId() { return id; }
    public Long getCamaraId() { return camaraId; }
    public String getTipo() { return tipo; }
    public double getValor() { return valor; }
    public Instant getFecha() { return fecha; }
    public boolean isResuelta() { return resuelta; }
}