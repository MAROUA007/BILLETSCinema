package com.cinema;

/**
 * VuePaiement
 * Membre 3 - Vue
 */
public class VuePaiement {
    // TODO: ajouter attributs et méthodes
    public void afficherDemandePaiement(double montant, String mode) {
        System.out.println("\n PAIEMENT");
        System.out.println("Montant : " + montant + "DA");
        System.out.println("Mode de paiement : " + mode);
    }

    public void afficherPaiementReussi(Transaction transaction) {
        System.out.println("\n PAIEMENT ACCEPTÉ");
        System.out.println(transaction.getRecapitulatif());
    }

    public void afficherPaiementEchoue() {
        System.out.println("\n PAIEMENT ÉCHOUÉ");
    }
}
