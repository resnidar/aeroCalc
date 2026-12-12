package com.resnidar.aeroCalc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AltitudePressionTest {
    private final AltitudePression calc = new AltitudePression();
    @Test void altitudeDensiteIsaAuNiveauMer() { assertEquals(0, calc.altitudeDensite(1013.25, 15), 60); }
    @Test void altitudeDensiteAugmenteAvecChaleur() { assertTrue(calc.altitudeDensite(1013.25, 35) > 1500); }
    @Test void pressionAuNiveauMer() { assertEquals(1013.25, calc.pressionSuivantAltitude(0), 0.01); }
    @Test void pressionDiminueAvecAltitude() { assertEquals(697, calc.pressionSuivantAltitude(10000), 15); }
    @Test void temperatureIsa() { assertEquals(15, calc.temperatureSuivantAltitude(0), 0.01); assertEquals(-4.8, calc.temperatureSuivantAltitude(10000), 0.2); }
    @Test void valeursInvalides() {
        assertThrows(IllegalArgumentException.class, () -> calc.altitudeDensite(0, 15));
        assertThrows(IllegalArgumentException.class, () -> calc.pressionSuivantAltitude(100000));
    }
}
