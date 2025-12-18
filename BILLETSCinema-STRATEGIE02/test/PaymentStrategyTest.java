package test;
import com.cinema.ControleurPaiement;
import com.cinema.UserManager;
/**
 * PaymentStrategyTest
 * Test - Membre 3
 */

public class PaymentStrategyTest {
    // TODO: ajouter attributs et méthodes
    public static void main(String[] args) {
        System.out.println("TEST COMPLET DU SYSTÈME DE PAIEMENT ");
        System.out.println("=========================================\n");

        // 1. Initialiser UserManager (Membre 2)
        System.out.println("Initialisation UserManager...");
        UserManager userManager = UserManager.getInstance();

        // 2. Connecter un utilisateur pour tester
        System.out.println("Connexion utilisateur test...");
        boolean connecte = userManager.connecter("ali@email.com", "pass123");
        System.out.println("Connecté: " + connecte);

        if (connecte) {
            // 3. Tester le système de paiement
            ControleurPaiement controleurPaiement = new ControleurPaiement();
            controleurPaiement.tester();
        } else {
            System.out.println(" Impossible de tester sans utilisateur connecté");
            System.out.println("Demande à Membre 2 de vérifier UserManager"); // à enlever
        }
    }
}

