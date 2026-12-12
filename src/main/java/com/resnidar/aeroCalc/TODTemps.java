package com.resnidar.aeroCalc;

/** Temps avant le point de début de descente (Top of Descent). */
public class TODTemps {
    public long todSecondesTotales(double altitudeActuelle, double altitudeDesiree, double vitesseVerticaleFpm) {
        if (vitesseVerticaleFpm <= 0) throw new IllegalArgumentException("La vitesse verticale doit être positive.");
        if (altitudeActuelle <= altitudeDesiree) throw new IllegalArgumentException("L'altitude actuelle doit être supérieure à l'altitude désirée.");
        return Math.round((altitudeActuelle - altitudeDesiree) / vitesseVerticaleFpm * 60);
    }
    public long todMinutes(double altitudeActuelle, double altitudeDesiree, double vitesseVerticaleFpm) {
        return todSecondesTotales(altitudeActuelle, altitudeDesiree, vitesseVerticaleFpm) / 60;
    }
    public long todSecondes(double altitudeActuelle, double altitudeDesiree, double vitesseVerticaleFpm) {
        return todSecondesTotales(altitudeActuelle, altitudeDesiree, vitesseVerticaleFpm) % 60;
    }
}
