package com.cinema;
import com.cinema.Transaction;
import com.cinema.Utilisateur;
/**
 * PayPalPayment
 * Membre 3
 */
// !!!!!!!!!!!! voir si on garde cette classe !!!!!!!!!!
public class PayPalPayment implements PaymentStrategy {
    // TODO: ajouter attributs et méthodes
    private static final double FRAIS_PAYPAL = 0.03; // 3% de frais
    private static final String NOM_MODE = "PayPal";

    @Override
    public Transaction effectuerPaiement(double montant, Utilisateur utilisateur, String details) {
        System.out.println(" Connexion à PayPal...");

        // Vérifier l'email PayPal
        if (!estEmailValide(details)) {
            System.out.println(" Email PayPal invalide: " + details);
            return null;
        }

        // Simuler l'authentification PayPal
        boolean authentifie = simulerAuthentificationPayPal(details);
        if (!authentifie) {
            System.out.println(" Échec d'authentification PayPal");
            return null;
        }

        // Vérifier le solde
        boolean soldeSuffisant = verifierSoldePayPal(montant, details);
        if (!soldeSuffisant) {
            System.out.println(" Solde PayPal insuffisant");
            return null;
        }

        // Calculer le montant avec frais
        double montantAvecFrais = montant * (1 + FRAIS_PAYPAL);

        // Créer la transaction
        Transaction transaction = new Transaction(
                "T" + System.currentTimeMillis(),
                montant,
                montantAvecFrais - montant, // frais
                "PAYPAL",
                utilisateur,
                "Paiement PayPal vers: " + masquerEmail(details)
        );

        System.out.println(" Paiement PayPal réussi. Frais: " + (FRAIS_PAYPAL * 100) + "%");
        return transaction;
    }

    @Override
    public String getNomMode() {
        return NOM_MODE;
    }

    @Override
    public boolean estDisponible() {
        // Vérifier si le service PayPal est disponible (simulation)
        return true;
    }

    @Override
    public double getFrais() {
        return FRAIS_PAYPAL;
    }

    // === MÉTHODES PRIVÉES ===

    private boolean estEmailValide(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    private boolean simulerAuthentificationPayPal(String email) {
        // Simulation: 95% de chance de succès
        return Math.random() > 0.05;
    }

    private boolean verifierSoldePayPal(double montant, String email) {
        // Simulation: vérifier le solde
        double soldeSimule = 1000.0; // Solde simulé
        return soldeSimule >= montant;
    }

    private String masquerEmail(String email) {
        if (email == null || !email.contains("@")) return "***@***";
        String[] parties = email.split("@");
        if (parties[0].length() <= 2) {
            return "***@" + parties[1];
        }
        return parties[0].substring(0, 2) + "***@" + parties[1];
    }
}
