package com.resnidar.aeroCalc;

/** Calculs liés à l'atmosphère standard (ISA). Altitudes en pieds, pression en hPa, température en °C. */
public class AltitudePression {

    public double altitudeDensite(double pressionHpa, double temperatureC) {
        if (pressionHpa <= 0) throw new IllegalArgumentException("La pression doit être positive.");
        if (temperatureC <= -273.15) throw new IllegalArgumentException("Température impossible.");
        return 145442.15627 * (1 - Math.pow(0.28438 * pressionHpa / (temperatureC + 273.15), 0.23511));
    }

    public double pressionSuivantAltitude(double altitudeFt) {
        if (altitudeFt < -2000 || altitudeFt > 60000) throw new IllegalArgumentException("Altitude hors limites (-2000 à 60000 ft).");
        double km = altitudeFt * 0.0003048;
        return 1013.25 * Math.pow((31 - km) / (31 + km), 2);
    }

    public double temperatureSuivantAltitude(double altitudeFt) {
        return 15 - 6.5 * altitudeFt * 0.0003048;
    }
}
