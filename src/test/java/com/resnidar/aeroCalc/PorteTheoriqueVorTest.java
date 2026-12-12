package com.resnidar.aeroCalc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PorteTheoriqueVorTest {
    private final PorteTheoriqueVor calc = new PorteTheoriqueVor();
    @Test void porteeA10000Ft() { assertEquals(123, calc.porteTheoriqueVor(10000), 0.001); }
    @Test void porteeAuSol() { assertEquals(0, calc.porteTheoriqueVor(0)); }
    @Test void altitudeNegativeRefusee() { assertThrows(IllegalArgumentException.class, () -> calc.porteTheoriqueVor(-100)); }
}
