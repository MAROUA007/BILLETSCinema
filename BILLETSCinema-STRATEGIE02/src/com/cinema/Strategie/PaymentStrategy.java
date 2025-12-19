package com.cinema.Strategie;
import com.cinema.Modele.Transaction;
import com.cinema.Modele.Utilisateur;
/**
 * PaymentStrategy
 * Interface - Membre 3
 * Interface pour le patron Stratégie - Système de paiement
 * Permet d'implémenter différents algorithmes de paiement
 */
public interface PaymentStrategy {
    //!!!!!!!!!!!! a revoir !!!!!!!!!!!!!!!!!!!!
    /**
     * Effectue un paiement avec la stratégie choisie
     * @param montant Montant à payer
     * @param utilisateur Utilisateur qui effectue le paiement
     * @param details Informations spécifiques au mode de paiement
     * @return Transaction complétée ou null en cas d'échec
     */
    Transaction effectuerPaiement(double montant, Utilisateur utilisateur, String details);

    /**
     * Retourne le nom du mode de paiement
     * @return Nom du mode de paiement
     */
    String getNomMode();

    /**
     * Vérifie si le paiement est disponible
     * @return true si disponible
     */
    boolean estDisponible();

    /**
     * Retourne les frais associés à ce mode de paiement
     * @return Pourcentage de frais (0.0 à 1.0)
     */
    double getFrais();

}
