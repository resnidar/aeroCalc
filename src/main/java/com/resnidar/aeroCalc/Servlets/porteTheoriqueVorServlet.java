package com.resnidar.aeroCalc.Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class porteTheoriqueVorServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/porteTheoriqueVor.jsp").forward(request, response);
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            var calc = new com.resnidar.aeroCalc.PorteTheoriqueVor();
            double resultat = calc.porteTheoriqueVor(Formulaire.nombre(request, "altitudeEnPied"));
            request.setAttribute("test", Math.round(resultat * 10) / 10.0);
        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
        }
        request.getRequestDispatcher("/WEB-INF/porteTheoriqueVor.jsp").forward(request, response);
    }
}
