package com.cinema.Observateur;

import com.cinema.Modele.Reservation;
import com.cinema.Modele.Utilisateur;

/**
 * EmailNotifier - Envoie des notifications par email
 */
public class EmailNotifier implements BookingObserver {

    private String nom;
    private boolean actif;

    public EmailNotifier() {
        this("Email Notifier");
    }

    public EmailNotifier(String nom) {
        this.nom = nom;
        this.actif = true;
    }

    @Override
    public void update(Reservation reservation, String eventType) {
        if (!actif) return;

        Utilisateur user = reservation.getUtilisateur();
        String email = user.getEmail();

        System.out.println(" === ENVOI EMAIL ===");
        System.out.println("   À: " + email);
        System.out.println("   Sujet: Notification " + eventType);
        System.out.println("   Réservation: #" + reservation.getId());
        System.out.println("    Email envoyé!");
    }

    @Override
    public String getObserverName() {
        return nom;
    }

    @Override
    public String getObserverType() {
        return "EMAIL";
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }
}