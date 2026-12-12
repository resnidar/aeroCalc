package com.resnidar.aeroCalc;

public interface EnduranceInterface {
    String tempsRestant(double carburant, double consommationParHeure);
    double distanceRestante(double carburant, double consommationParHeure, double vitesse);
}
