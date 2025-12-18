package com.cinema;

/**
 * VueUtilisateur
 * Membre 2 - Vue
 */
public class VueUtilisateur {
    // TODO: ajouter attributs et méthodes
    public void afficherUtilisateur(Utilisateur utilisateur) {
        if (utilisateur == null) {
            System.out.println(" Aucun utilisateur connecté");
            return;
        }

        System.out.println("\n UTILISATEUR CONNECTÉ");
        System.out.println("Nom : " + utilisateur.getNom());
        System.out.println("Email : " + utilisateur.getEmail());
    }

    public void afficherConnexionReussie(Utilisateur utilisateur) {
        System.out.println(" Connexion réussie : " + utilisateur.getNom());
    }

    public void afficherDeconnexion() {
        System.out.println("ℹ Utilisateur déconnecté");
    }
}
