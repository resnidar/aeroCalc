package com.resnidar.aeroCalc.Servlets;

import jakarta.servlet.http.HttpServletRequest;

/** Lecture validée des champs numériques des formulaires. */
final class Formulaire {
    private Formulaire() {}
    static double nombre(HttpServletRequest request, String champ) {
        String valeur = request.getParameter(champ);
        if (valeur == null || valeur.isBlank()) throw new IllegalArgumentException("Champ manquant : " + champ);
        try {
            return Double.parseDouble(valeur.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valeur non numérique pour : " + champ);
        }
    }
}
