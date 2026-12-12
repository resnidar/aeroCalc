package com.resnidar.aeroCalc;

/**
 * Composantes du vent par rapport à la piste.
 * La direction du vent est celle d'où il vient (convention METAR).
 */
public class CalculVentTravers {

    /** Positif = vent de face, négatif = vent arrière. */
    public double ventDeFace(double directionVent, double forceVent, double directionPiste) {
        valider(forceVent);
        return arrondir(forceVent * Math.cos(Math.toRadians(directionVent - directionPiste)));
    }

    /** Positif = vent venant de la droite, négatif = venant de la gauche. */
    public double ventTraversier(double directionVent, double forceVent, double directionPiste) {
        valider(forceVent);
        return arrondir(forceVent * Math.sin(Math.toRadians(directionVent - directionPiste)));
    }

    private void valider(double forceVent) {
        if (forceVent < 0) throw new IllegalArgumentException("La force du vent ne peut pas être négative.");
    }

    private double arrondir(double v) {
        double r = Math.round(v * 10) / 10.0;
        return r == 0 ? 0 : r; // évite -0.0
    }
}
