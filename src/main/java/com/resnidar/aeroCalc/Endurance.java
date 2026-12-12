package com.resnidar.aeroCalc;

public class Endurance implements EnduranceInterface {
    @Override
    public String tempsRestant(double carburant, double consommationParHeure) {
        valider(carburant, consommationParHeure);
        long minutesTotales = Math.round(60 * carburant / consommationParHeure);
        return "Temps restant: " + (minutesTotales / 60) + "H et " + (minutesTotales % 60) + "min";
    }

    @Override
    public double distanceRestante(double carburant, double consommationParHeure, double vitesse) {
        valider(carburant, consommationParHeure);
        if (vitesse < 0) throw new IllegalArgumentException("La vitesse ne peut pas être négative.");
        return carburant / consommationParHeure * vitesse;
    }

    private void valider(double carburant, double consommation) {
        if (carburant < 0) throw new IllegalArgumentException("Le carburant ne peut pas être négatif.");
        if (consommation <= 0) throw new IllegalArgumentException("La consommation doit être positive.");
    }
}
