package com.resnidar.aeroCalc.Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class TODTempsServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/TODTemps.jsp").forward(request, response);
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            var calc = new com.resnidar.aeroCalc.TODTemps();
            double actuelle = Formulaire.nombre(request, "altitudeActuel");
            double desiree = Formulaire.nombre(request, "altitudeDesire");
            double vs = Formulaire.nombre(request, "vitesseVertical");
            request.setAttribute("min", calc.todMinutes(actuelle, desiree, vs));
            request.setAttribute("sec", calc.todSecondes(actuelle, desiree, vs));
        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
        }
        request.getRequestDispatcher("/WEB-INF/TODTemps.jsp").forward(request, response);
    }
}
