package com.hortofruticola.backend;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CamaraTest {

    private final Camara camara = new Camara("Camara 1", 0, 8, 80, 95);

    @Test
    void temperaturaDentroDelRangoNoGeneraAlerta() {
        assertFalse(camara.temperaturaFueraDeRango(5));
    }

    @Test
    void temperaturaPorEncimaDelMaximoGeneraAlerta() {
        assertTrue(camara.temperaturaFueraDeRango(12.5));
    }

    @Test
    void temperaturaPorDebajoDelMinimoGeneraAlerta() {
        assertTrue(camara.temperaturaFueraDeRango(-1));
    }

    @Test
    void temperaturaEnElLimiteNoGeneraAlerta() {
        assertFalse(camara.temperaturaFueraDeRango(8));
        assertFalse(camara.temperaturaFueraDeRango(0));
    }

    @Test
    void humedadFueraDeRangoGeneraAlerta() {
        assertTrue(camara.humedadFueraDeRango(97));
        assertTrue(camara.humedadFueraDeRango(70));
    }

    @Test
    void humedadDentroDelRangoNoGeneraAlerta() {
        assertFalse(camara.humedadFueraDeRango(90));
    }
}