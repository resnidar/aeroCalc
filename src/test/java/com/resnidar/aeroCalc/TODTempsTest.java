package com.resnidar.aeroCalc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TODTempsTest {
    private final TODTemps calc = new TODTemps();
    @Test void descenteSimple() { assertEquals(10, calc.todMinutes(11000, 1000, 1000)); assertEquals(0, calc.todSecondes(11000, 1000, 1000)); }
    @Test void descenteAvecSecondes() { assertEquals(6, calc.todMinutes(10000, 1000, 1400)); assertEquals(26, calc.todSecondes(10000, 1000, 1400)); }
    @Test void valeursInvalides() {
        assertThrows(IllegalArgumentException.class, () -> calc.todMinutes(1000, 11000, 1000));
        assertThrows(IllegalArgumentException.class, () -> calc.todMinutes(11000, 1000, 0));
    }
}
