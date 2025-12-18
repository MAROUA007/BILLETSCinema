package com.cinema;

import com.cinema.PricingStrategy;
import com.cinema.Utilisateur;
import com.cinema.TicketComponent;

/**
 * GroupPricing - Tarification de groupe
 */
public class GroupPricing implements PricingStrategy {

    private static final double REDUCTION_GROUPE = 0.20; // 20% de réduction
    private int tailleGroupeMin = 4; // Taille minimale du groupe

    @Override
    public double calculatePrice(TicketComponent ticket, Utilisateur user) {
        // Pour simplifier, on applique la réduction si le ticket est un forfait
        if (ticket.getType().equals("PACKAGE")) {
            double prixBase = ticket.getPrice();
            return prixBase * (1 - REDUCTION_GROUPE);
        }
        return ticket.getPrice();
    }

    @Override
    public String getStrategyName() {
        return "TARIFICATION GROUPE";
    }

    @Override
    public String getDescription() {
        return "Réduction de " + (REDUCTION_GROUPE * 100) + "% pour les groupes de " + tailleGroupeMin + " personnes ou plus";
    }
}