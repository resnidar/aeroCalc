package com.resnidar.aeroCalc.Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AltitudePressionServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/altitudePression.jsp").forward(request, response);
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            var calc = new com.resnidar.aeroCalc.AltitudePression();
            double altitude = calc.altitudeDensite(Formulaire.nombre(request, "pression"), Formulaire.nombre(request, "temperature"));
            request.setAttribute("altitude", Math.round(altitude));
        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
        }
        request.getRequestDispatcher("/WEB-INF/altitudePression.jsp").forward(request, response);
    }
}
