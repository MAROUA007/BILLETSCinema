package com.cinema;

import com.cinema.TicketComponent;
import java.util.ArrayList;
import java.util.List;



/**
 * Reservation
 * Membre 5 - Couche Modèle
 * Représente une réservation de billets
 */
public class Reservation {
    // === ATTRIBUTS ===
    private String id;
    private Utilisateur utilisateur;
    private TicketComponent ticketComponent;
    private String dateReservation;
    private String statut; // "CONFIRME", "ANNULE", "EN_ATTENTE"

    // === CONSTRUCTEURS ===
    public Reservation(String id, Utilisateur utilisateur,
                       TicketComponent ticketComponent, String dateReservation) {
        this.id = id;
        this.utilisateur = utilisateur;
        this.ticketComponent = ticketComponent;
        this.dateReservation = dateReservation;
        this.statut = "CONFIRME"; // Par défaut
    }

    // Constructeur simplifié (génère l'ID automatiquement)
    public Reservation(Utilisateur utilisateur, TicketComponent ticketComponent) {
        this.id = "RES" + System.currentTimeMillis();
        this.utilisateur = utilisateur;
        this.ticketComponent = ticketComponent;
        this.dateReservation = java.time.LocalDate.now().toString();
        this.statut = "CONFIRME";
    }

    // === GETTERS ===
    public String getId() { return id; }
    public Utilisateur getUtilisateur() { return utilisateur; }
    public TicketComponent getTicketComponent() { return ticketComponent; }
    public String getDateReservation() { return dateReservation; }
    public String getStatut() { return statut; }

    // === SETTERS ===
    public void setId(String id) { this.id = id; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }
    public void setTicketComponent(TicketComponent ticketComponent) {
        this.ticketComponent = ticketComponent;
    }
    public void setDateReservation(String dateReservation) {
        this.dateReservation = dateReservation;
    }
    public void setStatut(String statut) { this.statut = statut; }

    // === MÉTHODES MÉTIER ===

    /**
     * Calcule le prix total de la réservation
     */
    public double getPrixTotal() {
        return ticketComponent.getPrice();
    }

    /**
     * Annule la réservation
     */
    public void annuler() {
        this.statut = "ANNULE";
    }

    /**
     * Vérifie si la réservation est confirmée
     */
    public boolean estConfirmee() {
        return "CONFIRME".equals(statut);
    }

    /**
     * Affiche les détails de la réservation
     */
    public void afficherDetails() {
        System.out.println("=== Réservation N°" + id + " ===");
        System.out.println("Client: " + utilisateur.getNom() +
                " (" + utilisateur.getEmail() + ")");
        System.out.println("Date réservation: " + dateReservation);
        System.out.println("Statut: " + statut);
        System.out.println("--- Contenu ---");
        ticketComponent.display();
        System.out.println("Total: " + getPrixTotal() + "€");
        System.out.println("================");
    }

    /**
     * Retourne une description textuelle de la réservation
     */
    @Override
    public String toString() {
        return "Réservation #" + id +
                " - " + utilisateur.getNom() +
                " - " + getPrixTotal() + "€" +
                " - " + statut;
    }

    public void displayBookingDetails() {
    }
}