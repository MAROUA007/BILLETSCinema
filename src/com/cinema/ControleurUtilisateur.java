package com.cinema;

import com.cinema.UserManager;
import com.cinema.Utilisateur;
import com.cinema.Profil;
import java.util.List;
/**
 * ControleurUtilisateur
 * Membre 2 - Contrôleur
 * ControleurUtilisateur est un contrôleur chargé de gérer toutes les interactions liées aux utilisateurs :
 * connexion / déconnexion
 * inscription
 * affichage des utilisateurs
 * affichage du profil connecté
 */
public class ControleurUtilisateur {
    // TODO: ajouter attributs et méthodes
    private UserManager userManager;

    public ControleurUtilisateur() {
        userManager = UserManager.getInstance();
    }

    // === MÉTHODES D'AUTHENTIFICATION ===
    public boolean connecter(String email, String motDePasse) {
        return userManager.connecter(email, motDePasse);
    }

    public void deconnecter() {
        userManager.deconnecter();
    }

    // === MÉTHODES D'ACCÈS ===
    public Utilisateur getUtilisateurCourant() {
        return userManager.getUtilisateurCourant();
    }

    public boolean estConnecte() {
        return userManager.isConnected();
    }

    // === MÉTHODES D'AFFICHAGE ===
    public void afficherUtilisateurs() {
        List<Utilisateur> users = userManager.getUtilisateurs();
        System.out.println("\n=== UTILISATEURS ===");
        for (Utilisateur u : users) {
            System.out.println("• " + u);
        }
    }

    public void afficherProfilCourant() {
        if (estConnecte()) {
            Utilisateur user = getUtilisateurCourant();
            System.out.println("\n=== PROFIL ACTUEL ===");
            System.out.println("Nom : " + user.getNom());
            System.out.println("Email : " + user.getEmail());
            System.out.println("Type : " + user.getProfil());
        } else {
            System.out.println("️  Aucun utilisateur connecté");
        }
    }

    // === MÉTHODES MÉTIER ===
    public void inscrire(String nom, String email, String mdp, Profil profil) {
        String id = "U" + (userManager.getUtilisateurs().size() + 1);
        Utilisateur nouveau = new Utilisateur(id, nom, email, mdp, profil);
        userManager.ajouterUtilisateur(nouveau);
        System.out.println(" Inscription réussie ! Connectez-vous maintenant.");
    }

    // === MÉTHODE DE TEST (à voir si temporaire)===
    public void tester() {
        System.out.println(" TEST DU CONTRÔLEUR UTILISATEUR ");

        afficherUtilisateurs();

        // Test connexion
        System.out.println("\n TEST CONNEXION :");
        boolean connecte = connecter("ali@email.com", "pass123");
        System.out.println("Connexion réussie ? " + connecte);

        if (connecte) {
            afficherProfilCourant();

            // Test déconnexion
            System.out.println("\n TEST DÉCONNEXION :");
            deconnecter();
            System.out.println("Encore connecté ? " + estConnecte());
        }

        userManager.afficherStatistiques();
    }
}
