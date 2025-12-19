package com.cinema.Modele;

import java.util.Date;

/**
 * Transaction
 * Membre 3 - Couche Modèle
 */
public class Transaction {

    // === ATTRIBUTS ===
    private String id;
    private double montant;
    private double frais;
    private String modePaiement; // "CARTE", "PAYPAL", "ESPECES"
    private Utilisateur utilisateur;
    private Date date;
    private String description;
    private boolean estReussie;

    // === CONSTRUCTEURS ===
    public Transaction(String id, double montant, double frais, String modePaiement,
                       Utilisateur utilisateur, String description) {
        this.id = id;
        this.montant = montant;
        this.frais = frais;
        this.modePaiement = modePaiement;
        this.utilisateur = utilisateur;
        this.date = new Date(); // Date actuelle
        this.description = description;
        this.estReussie = true; // Par défaut, réussie
    }

    // === GETTERS ===
    public String getId() { return id; }
    public double getMontant() { return montant; }
    public double getFrais() { return frais; }
    public String getModePaiement() { return modePaiement; }
    public Utilisateur getUtilisateur() { return utilisateur; }
    public Date getDate() { return date; }
    public String getDescription() { return description; }
    public boolean isEstReussie() { return estReussie; }

    // === SETTERS ===
    public void setId(String id) { this.id = id; }
    public void setMontant(double montant) { this.montant = montant; }
    public void setFrais(double frais) { this.frais = frais; }
    public void setModePaiement(String modePaiement) { this.modePaiement = modePaiement; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }
    public void setDate(Date date) { this.date = date; }
    public void setDescription(String description) { this.description = description; }
    public void setEstReussie(boolean estReussie) { this.estReussie = estReussie; }

    // === MÉTHODES MÉTIER ===

    /**
     * Calcule le montant total (montant + frais)
     */
    public double getMontantTotal() {
        return montant + frais;
    }

    /**
     * Annule la transaction
     */
    public void annuler() {
        this.estReussie = false;
        this.description += " (ANNULÉE)";
    }

    /**
     * Vérifie si la transaction est récente (moins de 24h)
     */
    public boolean estRecente() {
        long maintenant = System.currentTimeMillis();
        long dateTransaction = date.getTime();
        long difference = maintenant - dateTransaction;
        return difference < (24 * 60 * 60 * 1000); // 24h en millisecondes
    }

    // === MÉTHODES D'AFFICHAGE ===

    @Override
    public String toString() {
        return String.format(
                "Transaction %s: %.2f DA (%s) - %s",
                id,
                getMontantTotal(),
                modePaiement,
                estReussie ? "Réussie" : "Annulée"
        );
    }

    /**
     * Retourne un récapitulatif détaillé
     */
    public String getRecapitulatif() {
        return String.format(
                "=== RÉCAPITULATIF DE TRANSACTION ===\n" +
                        "ID: %s\n" +
                        "Date: %s\n" +
                        "Montant: %.2f DA\n" +
                        "Frais: %.2f DA\n" +
                        "Total: %.2f DA\n" +
                        "Mode: %s\n" +
                        "Client: %s\n" +
                        "Statut: %s\n" +
                        "Description: %s",
                id,
                date,
                montant,
                frais,
                getMontantTotal(),
                modePaiement,
                utilisateur != null ? utilisateur.getNom() : "Inconnu",
                estReussie ? "Réussi" : "Annulé",
                description
        );
    }
}
