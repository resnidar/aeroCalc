package com.resnidar.aeroCalc.Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class CalculVentTraversServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/calculVentTravers.jsp").forward(request, response);
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            var calc = new com.resnidar.aeroCalc.CalculVentTravers();
            double dirVent = Formulaire.nombre(request, "directionVent");
            double force = Formulaire.nombre(request, "forceVent");
            double dirPiste = Formulaire.nombre(request, "directionAvion");
            double face = calc.ventDeFace(dirVent, force, dirPiste);
            double travers = calc.ventTraversier(dirVent, force, dirPiste);
            request.setAttribute("ventAvant", Math.max(face, 0));
            request.setAttribute("ventArriere", Math.max(-face, 0));
            request.setAttribute("ventDroit", Math.max(travers, 0));
            request.setAttribute("ventGauche", Math.max(-travers, 0));
        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
        }
        request.getRequestDispatcher("/WEB-INF/calculVentTravers.jsp").forward(request, response);
    }
}
