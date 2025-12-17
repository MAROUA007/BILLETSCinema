package com.cinema;
import com.cinema.Transaction;
import com.cinema.Utilisateur;
/**
 * CreditCardPayment
 * Implémentation de PaymentStrategy pour le paiement par carte de crédit
 * Membre 3
 */
//done
public class CreditCardPayment implements PaymentStrategy {

    private static final double FRAIS_CARTE = 0.02; // 2 % de frais supplémentaires sur le montant
    private static final String NOM_MODE = "Carte de Crédit";
    @Override
    public Transaction effectuerPaiement(double montant, Utilisateur utilisateur, String details) {
        System.out.println(" Traitement du paiement par carte de crédit...");

        // Simuler la validation de la carte
        if (!validerDetailsCarte(details)) {
            System.out.println(" Numéro de carte invalide");
            return null;
        }
        // Simuler le contact avec la banque (autorisation)
        boolean autorise = simulerAutorisationBancaire(montant, details);
        if (!autorise) {
            System.out.println(" Paiement refusé par la banque");
            return null;
        }

        // Calculer le montant avec frais
        double montantAvecFrais = montant * (1 + FRAIS_CARTE);//Ajoute 2 % au montant initial

        // Créer la transaction
        Transaction transaction = new Transaction(
                "T" + System.currentTimeMillis(),
                montant,
                montantAvecFrais - montant, // frais
                "CARTE",
                utilisateur,
                "Paiement carte: " + masquerNumeroCarte(details)
        );
        // confirmation
        System.out.println(" Paiement par carte accepté. Frais: " + (FRAIS_CARTE * 100) + "%");
        return transaction;
    }

    @Override
    public String getNomMode() {
        return NOM_MODE;
    }

    @Override
    public boolean estDisponible() {
        return true;//ce mode est toujours utilisable
    }

    @Override
    public double getFrais() {
        return FRAIS_CARTE; //2%
    }
    // === MÉTHODES PRIVÉES ===

    private boolean validerDetailsCarte(String details) {
        // Validation basique du numéro de carte (simulation)
        return details != null && details.length() >= 16 && details.matches("\\d+");
    }

    private boolean simulerAutorisationBancaire(double montant, String details) {
        // Simulation: d'autorisation bancaire
        return Math.random() > 0.1; // 90% de succès
    }

    private String masquerNumeroCarte(String numero) {
        if (numero == null || numero.length() < 4) return "****";
        return "****-****-****-" + numero.substring(numero.length() - 4);
    }
    // TODO: ajouter attributs et méthodes
}
