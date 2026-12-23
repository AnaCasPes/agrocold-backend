package com.hortofruticola.backend;

import org.springframework.stereotype.Service;

@Service
public class LecturaService {
    private final LecturaRepository lecturas;
    private final CamaraRepository camaras;
    private final AlertaRepository alertas;

    public LecturaService(LecturaRepository l, CamaraRepository c, AlertaRepository a) {
        lecturas = l;
        camaras = c;
        alertas = a;
    }

    public Lectura registrar(Lectura l) {
        Camara c = camaras.findById(l.camaraId()).orElseThrow();
        Lectura guardada = lecturas.save(l);
        if (c.temperaturaFueraDeRango(l.temperatura())) {
            alertas.save(new Alerta(c.getId(), "TEMPERATURA", l.temperatura()));
        }
        if (c.humedadFueraDeRango(l.humedad())) {
            alertas.save(new Alerta(c.getId(), "HUMEDAD", l.humedad()));
        }
        return guardada;
    }
}