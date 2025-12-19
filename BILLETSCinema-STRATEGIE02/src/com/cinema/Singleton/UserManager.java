package com.cinema.Singleton;
import com.cinema.Modele.Profil;
import com.cinema.Modele.Utilisateur;

import java.util.ArrayList;
import java.util.List;
/**
 * UserManager
 * Singleton - Membre 2
 * cette classe sert à
 * stockage des utilisateurs
 *
 * authentification (connexion / déconnexion)
 *
 * gestion de l’utilisateur connecté
 *
 * statistiques sur les profils
 */
public class UserManager {

    // === SINGLETON PATTERN ===
    private static UserManager instance;

    // === ATTRIBUTS ===
    private List<Utilisateur> utilisateurs;
    private Utilisateur utilisateurCourant;

    // === CONSTRUCTEUR PRIVÉ ===
    private UserManager() {
        utilisateurs = new ArrayList<>();
        initialiserDonneesExemple();
    }

    // === MÉTHODE D'ACCÈS UNIQUE ===
    public static UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    // === INITIALISATION ===
    private void initialiserDonneesExemple() {
        // Créer des profils
        Profil standard = new Profil("P1", Profil.STANDARD, 0);
        Profil etudiant = new Profil("P2", Profil.ETUDIANT, 30);
        Profil groupe = new Profil("P3", Profil.GROUPE, 20);

        // Créer des utilisateurs
        utilisateurs.add(new Utilisateur("U1", "Ali Dupont", "ali@email.com", "pass123", standard));
        utilisateurs.add(new Utilisateur("U2", "Amine Martin", "amine@email.com", "pass123", etudiant));
        utilisateurs.add(new Utilisateur("U3", "Celia Schmidt", "celia@email.com", "pass123", groupe));
    }

    // === MÉTHODES D'AUTHENTIFICATION ===
    public boolean connecter(String email, String motDePasse) {
        for (Utilisateur user : utilisateurs) {
            if (user.getEmail().equals(email) && user.verifierMotDePasse(motDePasse)) {
                utilisateurCourant = user;
                System.out.println(" Connecté : " + user.getNom());
                return true;
            }
        }
        System.out.println(" Échec de connexion");
        return false;
    }

    public void deconnecter() {
        utilisateurCourant = null;
        System.out.println(" Déconnecté");
    }

    // === MÉTHODES D'ACCÈS ===
    public Utilisateur getUtilisateurCourant() {
        return utilisateurCourant;
    }

    public boolean isConnected() {
        return utilisateurCourant != null;
    }

    public List<Utilisateur> getUtilisateurs() {
        return new ArrayList<>(utilisateurs);
    }

    // === GESTION DES UTILISATEURS ===
    public void ajouterUtilisateur(Utilisateur user) {
        utilisateurs.add(user);
        System.out.println(" Utilisateur ajouté : " + user.getNom());
    }

    public Utilisateur trouverParEmail(String email) {
        for (Utilisateur user : utilisateurs) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }

    // === STATISTIQUES ===
    public void afficherStatistiques() {
        System.out.println("=== STATISTIQUES UTILISATEURS ===");
        System.out.println("Total utilisateurs : " + utilisateurs.size());

        int etudiants = 0, groupes = 0, standards = 0;
        // avec switch
        for (Utilisateur u : utilisateurs) {
            switch (u.getProfil().getType()) {
                case Profil.ETUDIANT: etudiants++; break;
                case Profil.GROUPE: groupes++; break;
                default: standards++;
            }
        }
//        avec if
//        for (Utilisateur u : utilisateurs) {
//            if (u.getProfil().getType() == Profil.ETUDIANT) {
//                etudiants++;
//            } else if (u.getProfil().getType() == Profil.GROUPE) {
//                groupes++;
//            } else {
//                standards++;
//            }
//        }

        System.out.println("Standards : " + standards);
        System.out.println("Étudiants : " + etudiants);
        System.out.println("Groupes : " + groupes);

        if (isConnected()) {
            System.out.println("Utilisateur connecté : " + utilisateurCourant.getNom());
        } else {
            System.out.println("Aucun utilisateur connecté");
        }
    }
}
