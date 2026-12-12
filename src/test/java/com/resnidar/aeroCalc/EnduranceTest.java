package com.resnidar.aeroCalc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class EnduranceTest {
    private final Endurance calc = new Endurance();
    @Test void tempsRestant() { assertEquals("Temps restant: 2H et 30min", calc.tempsRestant(100, 40)); }
    @Test void distanceSansTroncature() { assertEquals(375, calc.distanceRestante(100, 40, 150), 0.001); assertEquals(166.7, calc.distanceRestante(50, 30, 100), 0.1); }
    @Test void consommationNulleRefusee() { assertThrows(IllegalArgumentException.class, () -> calc.tempsRestant(100, 0)); }
}
