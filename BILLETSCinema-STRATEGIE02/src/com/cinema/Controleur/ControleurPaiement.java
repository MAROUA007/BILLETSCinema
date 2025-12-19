package com.cinema.Controleur;
import com.cinema.Modele.Transaction;
import com.cinema.Modele.Utilisateur;
import com.cinema.Singleton.UserManager;
import com.cinema.Strategie.CashPayment;
import com.cinema.Strategie.CreditCardPayment;
import com.cinema.Strategie.PayPalPayment;
import com.cinema.Strategie.PaymentStrategy;

import java.util.ArrayList;
import java.util.List;
/**
 * ControleurPaiement
 * Membre 3 - Contrôleur
 */
// a revoir
public class ControleurPaiement {
    // TODO: ajouter attributs et méthodes
    private List<PaymentStrategy> strategiesDisponibles;
    private PaymentStrategy strategieCourante;
    private List<Transaction> historiqueTransactions;
    private UserManager userManager;

    // === CONSTRUCTEUR ===
    public ControleurPaiement() {
        this.strategiesDisponibles = new ArrayList<>();
        this.historiqueTransactions = new ArrayList<>();
        this.userManager = UserManager.getInstance();

        // Initialiser les stratégies disponibles
        initialiserStrategies();
    }

    // === INITIALISATION ===
    private void initialiserStrategies() {
        // Ajouter toutes les stratégies de paiement
        strategiesDisponibles.add(new CreditCardPayment());
        strategiesDisponibles.add(new PayPalPayment());
        strategiesDisponibles.add(new CashPayment());

        // Par défaut, utiliser la carte de crédit
        strategieCourante = strategiesDisponibles.get(0);
    }

    // === GESTION DES STRATÉGIES ===

    /**
     * Changer la stratégie de paiement courante
     */
    public boolean changerStrategie(String nomStrategie) {
        for (PaymentStrategy strategie : strategiesDisponibles) {
            if (strategie.getNomMode().equalsIgnoreCase(nomStrategie) && strategie.estDisponible()) {
                strategieCourante = strategie;
                System.out.println(" Stratégie changée: " + strategie.getNomMode());
                return true;
            }
        }
        System.out.println(" Stratégie non disponible: " + nomStrategie);
        return false;
    }

    /**
     * Liste toutes les stratégies disponibles
     */
    public void afficherStrategiesDisponibles() {
        System.out.println("\n=== MODES DE PAIEMENT DISPONIBLES ===");
        for (int i = 0; i < strategiesDisponibles.size(); i++) {
            PaymentStrategy strat = strategiesDisponibles.get(i);
            System.out.printf("%d. %s (Frais: %.1f%%) - %s\n",
                    i + 1,
                    strat.getNomMode(),
                    strat.getFrais() * 100,
                    strat.estDisponible() ? " Disponible" : "Indisponible"
            );
        }
        System.out.println("Stratégie courante: " + strategieCourante.getNomMode());
    }

    // === GESTION DES PAIEMENTS ===

    /**
     * Effectuer un paiement avec la stratégie courante
     */
    public Transaction effectuerPaiement(double montant, String detailsPaiement) {
        // Vérifier qu'un utilisateur est connecté
        Utilisateur utilisateur = userManager.getUtilisateurCourant();
        if (utilisateur == null) {
            System.out.println(" Aucun utilisateur connecté");
            return null;
        }

        // Vérifier que la stratégie est disponible
        if (!strategieCourante.estDisponible()) {
            System.out.println(" Ce mode de paiement est temporairement indisponible");
            return null;
        }

        System.out.println("\n💳 DÉBUT DU PAIEMENT");
        System.out.println("Client: " + utilisateur.getNom());
        System.out.println("Montant: " + montant + "DA");
        System.out.println("Mode: " + strategieCourante.getNomMode());

        // Effectuer le paiement
        Transaction transaction = strategieCourante.effectuerPaiement(montant, utilisateur, detailsPaiement);

        if (transaction != null) {
            // Ajouter à l'historique
            historiqueTransactions.add(transaction);

            // Afficher le récapitulatif
            System.out.println("\n" + transaction.getRecapitulatif());

            // Si le paiement est en espèces, attendre confirmation
            if (strategieCourante instanceof CashPayment) {
                System.out.println("\n Veuillez présenter ce récapitulatif au caissier.");
            }
        } else {
            System.out.println(" Le paiement a échoué");
        }

        return transaction;
    }

    /**
     * Annuler une transaction
     */
    public boolean annulerTransaction(String transactionId) {
        for (Transaction transaction : historiqueTransactions) {
            if (transaction.getId().equals(transactionId) && transaction.isEstReussie()) {
                transaction.annuler();
                System.out.println(" Transaction " + transactionId + " annulée");
                return true;
            }
        }
        System.out.println(" Transaction non trouvée ou déjà annulée");
        return false;
    }

    // === HISTORIQUE ET STATISTIQUES ===

    public List<Transaction> getHistoriqueTransactions() {
        return new ArrayList<>(historiqueTransactions);
    }

    public void afficherHistorique() {
        System.out.println("\n=== HISTORIQUE DES TRANSACTIONS ===");
        if (historiqueTransactions.isEmpty()) {
            System.out.println("Aucune transaction");
        } else {
            for (Transaction t : historiqueTransactions) {
                System.out.println("• " + t);
            }
        }
    }

    public void afficherStatistiques() {
        System.out.println("\n=== STATISTIQUES DE PAIEMENT ===");
        System.out.println("Total transactions: " + historiqueTransactions.size());

        double totalMontant = 0;
        double totalFrais = 0;
        int reussies = 0;

        for (Transaction t : historiqueTransactions) {
            if (t.isEstReussie()) {
                totalMontant += t.getMontant();
                totalFrais += t.getFrais();
                reussies++;
            }
        }

        System.out.println("Transactions réussies: " + reussies);
        System.out.println("Montant total: " + String.format("%.2f", totalMontant) + "DA");
        System.out.println("Frais totaux: " + String.format("%.2f", totalFrais) + "DA");
        System.out.println("Total encaissé: " + String.format("%.2f", (totalMontant + totalFrais)) + "DA");
    }

    // === MÉTHODE DE TEST ===
    public void tester() {
        System.out.println("TEST DU SYSTÈME DE PAIEMENT ");
        System.out.println("=================================\n");

        // 1. Afficher les stratégies disponibles
        afficherStrategiesDisponibles();

        // 2. Simuler un utilisateur connecté (nécessite que Membre 2 ait implémenté)
        System.out.println("\n--- Simulation utilisateur ---");
        // Note: Tu dois t'assurer qu'un utilisateur est connecté via UserManager

        // 3. Tester chaque stratégie
        System.out.println("\n--- Test Carte de Crédit ---");
        changerStrategie("Carte de Crédit");
        effectuerPaiement(25.50, "1234567812345678");

        System.out.println("\n--- Test PayPal ---");
        changerStrategie("PayPal");
        effectuerPaiement(30.00, "client@email.com");

        System.out.println("\n--- Test Espèces ---");
        changerStrategie("Espèces");
        effectuerPaiement(15.75, "CB123");

        // 4. Afficher l'historique
        System.out.println("\n--- Historique ---");
        afficherHistorique();

        // 5. Statistiques
        afficherStatistiques();

        System.out.println("\n Tests de paiement terminés");
    }
}
