package com.cinema;

import com.cinema.PricingStrategy;
import com.cinema.Utilisateur;
import com.cinema.TicketComponent;

/**
 * StandardPricing - Tarification normale sans réduction
 */
public class StandardPricing implements PricingStrategy {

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