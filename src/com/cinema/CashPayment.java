package com.cinema;
import com.cinema.Transaction;
import com.cinema.Utilisateur;


/**
 * CashPayment
 * Membre 3
 */
//done
public class CashPayment implements PaymentStrategy {
    private static final double FRAIS_ESPECES = 0.0;
    private static final String NOM_MODE = "ESPECES";


    @Override
    public Transaction effectuerPaiement(double montant, Utilisateur utilisateur, String details) {
        System.out.println(" Paiement en espèces à la caisse...");

        // Pour le paiement en espèces, on attend la confirmation du caissier
        System.out.println("Veuillez remettre " + montant + "DA au caissier.");

        // Simuler l'attente de la confirmation
        boolean confirmation = demanderConfirmationCaissier();
        if (!confirmation) {
            System.out.println(" Paiement annulé par le caissier");

            // Créer la transaction
            Transaction transaction = new Transaction(
                    "T" + System.currentTimeMillis(),
                    montant,
                    FRAIS_ESPECES, // pas de frais
                    "ESPECES",
                    utilisateur,
                    "Paiement en espèces à la caisse"
            );

            System.out.println(" Paiement en espèces accepté. Aucun frais.");
            return transaction;
        }
        return null;
    }


    @Override
    public String getNomMode() {
        return NOM_MODE;
    }

    @Override
    public boolean estDisponible() {
        return true;
    }

    @Override
    public double getFrais() {
        return FRAIS_ESPECES;
    }
    // TODO: ajouter attributs et méthodes
    // === MÉTHODES PRIVÉES ===

    private boolean demanderConfirmationCaissier() {
        // Simulation: 99% de chance que le caissier accepte
        return Math.random() > 0.01;
    }


}
