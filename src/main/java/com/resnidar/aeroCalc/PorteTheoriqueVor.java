package com.resnidar.aeroCalc;

public class PorteTheoriqueVor implements PorteTheoriqueVorInterface {
    /** Portée théorique en milles nautiques : 1,23 × √altitude (ft). */
    @Override
    public double porteTheoriqueVor(double altitudeFt) {
        if (altitudeFt < 0) throw new IllegalArgumentException("L'altitude ne peut pas être négative.");
        return 1.23 * Math.sqrt(altitudeFt);
    }
}
