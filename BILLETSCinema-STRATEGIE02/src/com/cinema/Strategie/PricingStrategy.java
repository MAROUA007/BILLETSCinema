package com.cinema.Strategie;

import com.cinema.Modele.Utilisateur;
import com.cinema.Composition.TicketComponent;

/**
 * PricingStrategy - Interface pour les stratégies de tarification
 * Membre 4 - Patron Stratégie
 */
public interface PricingStrategy {

    /**
     * Calcule le prix final d'un billet pour un utilisateur donné
     * @param ticket Le billet ou forfait à tarifier
     * @param user L'utilisateur qui achète
     * @return Le prix final après application de la stratégie
     */
    double calculatePrice(TicketComponent ticket, Utilisateur user);

    /**
     * Retourne le nom de la stratégie
     */
    String getStrategyName();

    /**
     * Retourne une description de la stratégie
     */
    String getDescription();
}