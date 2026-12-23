package com.hortofruticola.backend;

import jakarta.persistence.*;

@Entity
public class Camara {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private double tempMin, tempMax, humMin, humMax;

    public Long getId() { return id; }

    public String getNombre() { return nombre; }
    public double getTempMin() { return tempMin; }
    public double getTempMax() { return tempMax; }
    public double getHumMin() { return humMin; }
    public double getHumMax() { return humMax; }

    public boolean temperaturaFueraDeRango(double t) {
        return t < tempMin || t > tempMax;
    }

    public boolean humedadFueraDeRango(double h) {
        return h < humMin || h > humMax;
    }
    public Camara() {}

    public Camara(String nombre, double tempMin, double tempMax, double humMin, double humMax) {
        this.nombre = nombre;
        this.tempMin = tempMin;
        this.tempMax = tempMax;
        this.humMin = humMin;
        this.humMax = humMax;
    }
}
