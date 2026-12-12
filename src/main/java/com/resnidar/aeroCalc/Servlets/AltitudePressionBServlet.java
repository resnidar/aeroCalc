package com.resnidar.aeroCalc.Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AltitudePressionBServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/altitudePressionB.jsp").forward(request, response);
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            var calc = new com.resnidar.aeroCalc.AltitudePression();
            double altitude = Formulaire.nombre(request, "altitude");
            request.setAttribute("pression", Math.round(calc.pressionSuivantAltitude(altitude)));
            request.setAttribute("temperature", Math.round(calc.temperatureSuivantAltitude(altitude)));
        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
        }
        request.getRequestDispatcher("/WEB-INF/altitudePressionB.jsp").forward(request, response);
    }
}
