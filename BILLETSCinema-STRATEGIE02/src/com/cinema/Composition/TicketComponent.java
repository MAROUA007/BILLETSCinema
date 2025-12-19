package com.cinema.Composition;

/**
 * TicketComponent - Interface pour le patron Composite
 * Membre 5 - Patron Composite
 */
public abstract class TicketComponent {

    // Méthodes communes à tous les composants
    public abstract double getPrice();
    public abstract String getDescription();
    public abstract String getType();

    // Méthodes pour le composite (par défaut pour les feuilles)
    public void addComponent(TicketComponent component) {
        throw new UnsupportedOperationException("Opération non supportée");
    }

    public void removeComponent(TicketComponent component) {
        throw new UnsupportedOperationException("Opération non supportée");
    }

    public void display() {
        System.out.println(getDescription() + " - " + getPrice() + "€");
    }
}