package com.cinema.Strategie;

import com.cinema.Composition.TicketComponent;
import com.cinema.Modele.Utilisateur;

/**
 * StandardPricing - Tarification normale sans réduction
 */
public class StandardPricing implements StudentPricing.PricingStrategy {

    @Override
    public double calculatePrice(TicketComponent ticket, Utilisateur user) {
        return ticket.getPrice(); // Prix de base sans modification
    }

    @Override
    public String getStrategyName() {
        return "TARIFICATION STANDARD";
    }

    @Override
    public String getDescription() {
        return "Prix standard sans réduction";
    }
}