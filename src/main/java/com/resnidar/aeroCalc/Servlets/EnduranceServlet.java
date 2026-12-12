package com.resnidar.aeroCalc.Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class EnduranceServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/endurance.jsp").forward(request, response);
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            var calc = new com.resnidar.aeroCalc.Endurance();
            double carburant = Formulaire.nombre(request, "quantiteCarburant");
            double conso = Formulaire.nombre(request, "consommationHeure");
            double vitesse = Formulaire.nombre(request, "vitesse");
            request.setAttribute("tempsCarburantRestant", calc.tempsRestant(carburant, conso));
            request.setAttribute("distanceRestante", Math.round(calc.distanceRestante(carburant, conso, vitesse)));
        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
        }
        request.getRequestDispatcher("/WEB-INF/endurance.jsp").forward(request, response);
    }
}
