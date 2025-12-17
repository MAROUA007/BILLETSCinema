package test;
import com.cinema.UserManager;
/**
 * UserManagerTest
 * Test - Membre 2
 */
// voir si on garde ça
public class UserManagerTest {
    // TODO: ajouter attributs et méthodes
    public static void main(String[] args) {
        System.out.println(" TEST USERMANAGER SIMPLE"); // 1user
        System.out.println("==========================\n");

        // 1. Récupérer l'instance
        UserManager userManager = UserManager.getInstance();
        System.out.println("Instance créée : " + (userManager != null));

        // 2. Essayer de se connecter
        System.out.println("\nTentative de connexion...");
        boolean connecte = userManager.connecter("ali@email.com", "pass123");
        System.out.println("Connecté : " + connecte);


        // 3. Afficher l'utilisateur courant
        if (connecte) {
            System.out.println("Utilisateur courant : " + userManager.getUtilisateurCourant());
        }

        // 4. Afficher tous les utilisateurs
        System.out.println("\nListe des utilisateurs :");
        userManager.afficherStatistiques();
    }
}
