package com.resnidar.aeroCalc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CalculVentTraversTest {
    private final CalculVentTravers calc = new CalculVentTravers();
    @Test void ventPleinDeFace() { assertEquals(20, calc.ventDeFace(360, 20, 360)); assertEquals(0, calc.ventTraversier(360, 20, 360)); }
    @Test void ventArriere() { assertEquals(-20, calc.ventDeFace(180, 20, 360)); }
    @Test void ventDeDroite() { assertEquals(20, calc.ventTraversier(90, 20, 360)); assertEquals(0, calc.ventDeFace(90, 20, 360)); }
    @Test void ventDeGauche() { assertEquals(-20, calc.ventTraversier(270, 20, 360)); }
    @Test void ventA45Degres() { assertEquals(14.1, calc.ventDeFace(45, 20, 360), 0.01); assertEquals(14.1, calc.ventTraversier(45, 20, 360), 0.01); }
    @Test void forceNegativeRefusee() { assertThrows(IllegalArgumentException.class, () -> calc.ventDeFace(360, -5, 360)); }
}
