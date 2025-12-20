package com.cinema;

import com.cinema.Modele.Reservation;
import com.cinema.Modele.Utilisateur;
import com.cinema.Modele.Profil;
import com.cinema.Controleur.ControleurUtilisateur;
import com.cinema.Controleur.ControleurReservation;
import com.cinema.Controleur.ControleurFilm;
import com.cinema.Controleur.NotificationControleur;
import com.cinema.Vue.VueReservation;
import com.cinema.Vue.VueFilm;
import com.cinema.Vue.VueUtilisateur;

import java.util.Scanner;
import java.util.List;

/**
 * Main - Classe principale avec système d'authentification
 *
 * Gère l'authentification des utilisateurs (admin/client)
 * Affiche des menus différents selon le type d'utilisateur
 */
public class Main {

    // === ATTRIBUTS ===
    private static Scanner scanner = new Scanner(System.in);
    private static ControleurUtilisateur controleurUtilisateur;
    private static ControleurReservation controleurReservation;
    private static ControleurFilm controleurFilm;
    private static NotificationControleur controleurNotification;
    private static Utilisateur utilisateurConnecte;

    // === CODES COULEURS ===
    private static final String RESET = "\u001B[0m";
    private static final String ROUGE = "\u001B[31m";
    private static final String VERT = "\u001B[32m";
    private static final String JAUNE = "\u001B[33m";
    private static final String BLEU = "\u001B[34m";
    private static final String MAGENTA = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String GRAS = "\u001B[1m";

    // === MÉTHODE PRINCIPALE ===
    public static void main(String[] args) {
        System.out.println(couleur(CYAN, "\n╔══════════════════════════════════════╗"));
        System.out.println(couleur(CYAN, "║    🎬 CINÉMA RESERVATION SYSTEM     ║"));
        System.out.println(couleur(CYAN, "║          Projet GL2 - MVC           ║"));
        System.out.println(couleur(CYAN, "╚══════════════════════════════════════╝"));

        // Initialiser les contrôleurs
        initialiserSysteme();

        // Boucle principale
        boolean quitter = false;
        while (!quitter) {
            if (utilisateurConnecte == null) {
                // Écran de connexion
                quitter = !afficherEcranConnexion();
            } else {
                // Menu selon le type d'utilisateur
                if (estAdmin()) {
                    quitter = !afficherMenuAdmin();
                } else {
                    quitter = !afficherMenuClient();
                }
            }
        }

        fermerSysteme();
        System.out.println(couleur(VERT, "\n👋 Au revoir ! À bientôt au cinéma !"));
    }

    // === INITIALISATION ===

    private static void initialiserSysteme() {
        System.out.println(couleur(JAUNE, "\n🔧 Initialisation du système..."));

        // Créer les contrôleurs
        controleurUtilisateur = new ControleurUtilisateur();
        controleurReservation = new ControleurReservation();
        controleurFilm = new ControleurFilm();
        controleurNotification = new NotificationControleur();

        // Créer des utilisateurs par défaut
        creerUtilisateursParDefaut();

        System.out.println(couleur(VERT, "✅ Système initialisé avec succès !"));
        pause(1);
    }

    private static void creerUtilisateursParDefaut() {
        // Administrateur
        Profil profilAdmin = new Profil("ADMIN", "Administrateur système");
        Utilisateur admin = new Utilisateur("ADMIN001", "Admin Cinéma",
                "admin@cinema.com", "admin123", profilAdmin);

        // Client
        Profil profilClient = new Profil("CLIENT", "Client régulier");
        Utilisateur client = new Utilisateur("CLIENT001", "Jean Dupont",
                "client@email.com", "client123", profilClient);

        // Étudiant
        Profil profilEtudiant = new Profil("ETUDIANT", "Étudiant universitaire");
        Utilisateur etudiant = new Utilisateur("ETU001", "Marie Étudiante",
                "etudiant@univ.edu", "etudiant123", profilEtudiant);

        // Ajouter via contrôleur (simulé)
        System.out.println(couleur(CYAN, "📝 Création des comptes par défaut..."));
    }

    // === ÉCRAN DE CONNEXION ===

    private static boolean afficherEcranConnexion() {
        effacerConsole();
        System.out.println(couleur(BLEU, "\n╔══════════════════════════════════════╗"));
        System.out.println(couleur(BLEU, "║         CONNEXION AU SYSTÈME         ║"));
        System.out.println(couleur(BLEU, "╚══════════════════════════════════════╝"));

        System.out.println(couleur(CYAN, "\n🔐 Veuillez vous connecter :"));

        // Email
        System.out.print(couleur(JAUNE, "  Email : "));
        String email = scanner.nextLine();

        // Mot de passe
        System.out.print(couleur(JAUNE, "  Mot de passe : "));
        String motDePasse = scanner.nextLine();

        // Tentative de connexion (simulée)
        boolean connexionReussie = simulerConnexion(email, motDePasse);

        if (connexionReussie) {
            afficherMessageSucces("Connexion réussie !");
            return true;
        } else {
            afficherMessageErreur("Échec de connexion. Vérifiez vos identifiants.");

            // Options après échec
            System.out.println(couleur(JAUNE, "\n📌 Options :"));
            System.out.println("  1. Réessayer");
            System.out.println("  2. Créer un compte client");
            System.out.println("  3. Quitter");

            System.out.print(couleur(JAUNE, "\n👉 Votre choix : "));
            int choix = lireEntier();

            switch (choix) {
                case 2:
                    creerCompteClient();
                    return true;
                case 3:
                    return false;
                default:
                    return true;
            }
        }
    }

    private static boolean simulerConnexion(String email, String motDePasse) {
        // Simulation de connexion
        if (email.equals("admin@cinema.com") && motDePasse.equals("admin123")) {
            Profil profilAdmin = new Profil("ADMIN", "Administrateur");
            utilisateurConnecte = new Utilisateur("ADMIN001", "Admin", email, motDePasse, profilAdmin);
            return true;
        } else if (email.equals("client@email.com") && motDePasse.equals("client123")) {
            Profil profilClient = new Profil("CLIENT", "Client");
            utilisateurConnecte = new Utilisateur("CLIENT001", "Client", email, motDePasse, profilClient);
            return true;
        } else if (email.equals("etudiant@univ.edu") && motDePasse.equals("etudiant123")) {
            Profil profilEtudiant = new Profil("ETUDIANT", "Étudiant");
            utilisateurConnecte = new Utilisateur("ETU001", "Étudiant", email, motDePasse, profilEtudiant);
            return true;
        }
        return false;
    }

    private static void creerCompteClient() {
        effacerConsole();
        System.out.println(couleur(BLEU, "\n╔══════════════════════════════════════╗"));
        System.out.println(couleur(BLEU, "║        CRÉATION DE COMPTE           ║"));
        System.out.println(couleur(BLEU, "╚══════════════════════════════════════╝"));

        System.out.println(couleur(CYAN, "\nRemplissez vos informations :"));

        // Nom
        System.out.print("  Nom complet : ");
        String nom = scanner.nextLine();

        // Email
        System.out.print("  Email : ");
        String email = scanner.nextLine();

        // Mot de passe
        String motDePasse;
        while (true) {
            System.out.print("  Mot de passe (min 6 caractères) : ");
            motDePasse = scanner.nextLine();
            if (motDePasse.length() >= 6) {
                break;
            }
            System.out.println(couleur(ROUGE, "  ❌ Le mot de passe doit faire au moins 6 caractères"));
        }

        // Type de compte
        System.out.println(couleur(CYAN, "\nType de compte :"));
        System.out.println("  1. Client standard");
        System.out.println("  2. Étudiant (réduction 30%)");

        System.out.print(couleur(JAUNE, "\n👉 Votre choix : "));
        int type = lireEntier();

        // Créer le profil
        Profil profil;
        if (type == 2) {
            profil = new Profil("ETUDIANT", "Étudiant");
            System.out.print("  Nom de l'université : ");
            String universite = scanner.nextLine();
        } else {
            profil = new Profil("CLIENT", "Client");
        }

        // Créer l'utilisateur
        String id = "USER" + System.currentTimeMillis();
        utilisateurConnecte = new Utilisateur(id, nom, email, motDePasse, profil);

        afficherMessageSucces("Compte créé avec succès !");
        System.out.println(couleur(CYAN, "\n🎉 Bienvenue " + nom + " !"));
        pause(2);
    }

    // === MENU ADMIN ===

    private static boolean afficherMenuAdmin() {
        effacerConsole();
        System.out.println(couleur(MAGENTA, "\n╔══════════════════════════════════════╗"));
        System.out.println(couleur(MAGENTA, "║        🛠️  PANEL ADMINISTRATEUR      ║"));
        System.out.println(couleur(MAGENTA, "╠══════════════════════════════════════╣"));
        System.out.println(couleur(MAGENTA, "║ Connecté en tant que : ") +
                couleur(GRAS, utilisateurConnecte.getNom()) + couleur(MAGENTA, " ║"));
        System.out.println(couleur(MAGENTA, "╚══════════════════════════════════════╝"));

        System.out.println(couleur(CYAN, "\n📋 MENU ADMINISTRATION :"));
        System.out.println("  1.  Gestion des films");
        System.out.println("  2.  Gestion des salles");
        System.out.println("  3.  Programmation des séances");
        System.out.println("  4.  Voir toutes les réservations");
        System.out.println("  5.  Statistiques du cinéma");
        System.out.println("  6.  Gestion des utilisateurs");
        System.out.println("  7.  Gestion des notifications");
        System.out.println("  8.  Système de tarification");
        System.out.println("  9.  Configuration du système");
        System.out.println("  10. Voir mon profil");
        System.out.println("  0.  Déconnexion");

        System.out.print(couleur(JAUNE, "\n👉 Votre choix : "));
        int choix = lireEntier();

        switch (choix) {
            case 1:
                gererFilms();
                break;
            case 2:
                gererSalles();
                break;
            case 3:
                programmerSeances();
                break;
            case 4:
                voirToutesReservations();
                break;
            case 5:
                afficherStatistiques();
                break;
            case 6:
                gererUtilisateurs();
                break;
            case 7:
                gererNotifications();
                break;
            case 8:
                gererTarification();
                break;
            case 9:
                configurerSysteme();
                break;
            case 10:
                afficherProfil();
                break;
            case 0:
                deconnecter();
                return true;
            default:
                afficherMessageErreur("Choix invalide");
        }

        if (choix != 0) {
            System.out.print(couleur(JAUNE, "\nAppuyez sur Entrée pour continuer..."));
            scanner.nextLine();
        }

        return true;
    }

    // === MENU CLIENT ===

    private static boolean afficherMenuClient() {
        effacerConsole();

        // En-tête avec type de compte
        String typeCompte = estEtudiant() ? "🎓 ÉTUDIANT" : "🎬 CLIENT";
        String reduction = estEtudiant() ? couleur(VERT, " (Réduction 30%)") : "";

        System.out.println(couleur(BLEU, "\n╔══════════════════════════════════════╗"));
        System.out.println(couleur(BLEU, "║          " + typeCompte + "           " + reduction + couleur(BLEU, " ║")));
        System.out.println(couleur(BLEU, "╠══════════════════════════════════════╣"));
        System.out.println(couleur(BLEU, "║ Bienvenue : ") +
                couleur(GRAS, utilisateurConnecte.getNom()) + couleur(BLEU, " ║"));
        System.out.println(couleur(BLEU, "╚══════════════════════════════════════╝"));

        System.out.println(couleur(CYAN, "\n📋 MENU PRINCIPAL :"));
        System.out.println("  1.  Réserver un billet");
        System.out.println("  2.  Réserver un forfait");
        System.out.println("  3.  Voir mes réservations");
        System.out.println("  4.  Annuler une réservation");
        System.out.println("  5.  Films à l'affiche");
        System.out.println("  6.  Séances du jour");
        System.out.println("  7.  Rechercher un film");
        System.out.println("  8.  Mes notifications");
        System.out.println("  9.  Mon profil");
        System.out.println("  10. Offres spéciales");
        System.out.println("  0.  Déconnexion");

        System.out.print(couleur(JAUNE, "\n👉 Votre choix : "));
        int choix = lireEntier();

        switch (choix) {
            case 1:
                reserverBillet();
                break;
            case 2:
                reserverForfait();
                break;
            case 3:
                voirMesReservations();
                break;
            case 4:
                annulerReservation();
                break;
            case 5:
                voirFilmsAffiche();
                break;
            case 6:
                voirSeancesJour();
                break;
            case 7:
                rechercherFilm();
                break;
            case 8:
                voirNotifications();
                break;
            case 9:
                afficherProfil();
                break;
            case 10:
                voirOffresSpeciales();
                break;
            case 0:
                deconnecter();
                return true;
            default:
                afficherMessageErreur("Choix invalide");
        }

        if (choix != 0) {
            System.out.print(couleur(JAUNE, "\nAppuyez sur Entrée pour continuer..."));
            scanner.nextLine();
        }

        return true;
    }

    // === FONCTIONNALITÉS ADMIN ===

    private static void gererFilms() {
        System.out.println(couleur(MAGENTA, "\n🎬 GESTION DES FILMS"));
        // Implémentation de la gestion des films
        controleurFilm.afficherFilms();
    }

    private static void gererSalles() {
        System.out.println(couleur(MAGENTA, "\n🏨 GESTION DES SALLES"));
        // Implémentation de la gestion des salles
    }

    private static void programmerSeances() {
        System.out.println(couleur(MAGENTA, "\n⏰ PROGRAMMATION DES SÉANCES"));
        // Implémentation de la programmation
    }

    private static void voirToutesReservations() {
        System.out.println(couleur(MAGENTA, "\n📋 TOUTES LES RÉSERVATIONS"));
        controleurReservation.afficherToutesReservations();
    }

    private static void afficherStatistiques() {
        System.out.println(couleur(MAGENTA, "\n📊 STATISTIQUES DU CINÉMA"));
        controleurFilm.afficherStatistiques();
    }

    private static void gererUtilisateurs() {
        System.out.println(couleur(MAGENTA, "\n👥 GESTION DES UTILISATEURS"));
        controleurUtilisateur.afficherUtilisateurs();
    }

    private static void gererNotifications() {
        System.out.println(couleur(MAGENTA, "\n🔔 GESTION DES NOTIFICATIONS"));
        controleurNotification.afficherStatistiques();
    }

    private static void gererTarification() {
        System.out.println(couleur(MAGENTA, "\n💰 GESTION DE LA TARIFICATION"));
        // Implémentation de la tarification
    }

    private static void configurerSysteme() {
        System.out.println(couleur(MAGENTA, "\n⚙️  CONFIGURATION DU SYSTÈME"));
        System.out.println("  1. Paramètres d'affichage");
        System.out.println("  2. Paramètres de notification");
        System.out.println("  3. Sauvegarde des données");
        System.out.println("  4. Restauration");

        System.out.print(couleur(JAUNE, "\n👉 Votre choix : "));
        int choix = lireEntier();
        // Implémentation de la configuration
    }

    // === FONCTIONNALITÉS CLIENT ===

    private static void reserverBillet() {
        System.out.println(couleur(BLEU, "\n🎫 RÉSERVATION DE BILLET"));

        // Utiliser VueReservation
        VueReservation vue = new VueReservation(controleurReservation);
        vue.afficherCreationBilletSimple(utilisateurConnecte);
    }

    private static void reserverForfait() {
        System.out.println(couleur(BLEU, "\n🎁 RÉSERVATION DE FORFAIT"));

        // Utiliser VueReservation
        VueReservation vue = new VueReservation(controleurReservation);
        vue.afficherCreationForfait(utilisateurConnecte);
    }

    private static void voirMesReservations() {
        System.out.println(couleur(BLEU, "\n📋 MES RÉSERVATIONS"));

        // Utiliser VueReservation
        VueReservation vue = new VueReservation(controleurReservation);
        vue.afficherListeReservations(utilisateurConnecte);
    }

    private static void annulerReservation() {
        System.out.println(couleur(BLEU, "\n❌ ANNULATION DE RÉSERVATION"));

        System.out.print("ID de la réservation à annuler : ");
        String id = scanner.nextLine();

        com.cinema.Modele.Reservation res = controleurReservation.getReservation(id);
        if (res != null && res.getUtilisateur().equals(utilisateurConnecte)) {
            controleurReservation.annulerReservation(id);
            afficherMessageSucces("Réservation annulée");
        } else {
            afficherMessageErreur("Réservation non trouvée ou non autorisée");
        }
    }

    private static void voirFilmsAffiche() {
        System.out.println(couleur(BLEU, "\n🎬 FILMS À L'AFFICHE"));
        controleurFilm.afficherFilms();
    }

    private static void voirSeancesJour() {
        System.out.println(couleur(BLEU, "\n⏰ SÉANCES DU JOUR"));
        // Implémentation
    }

    private static void rechercherFilm() {
        System.out.println(couleur(BLEU, "\n🔍 RECHERCHER UN FILM"));

        System.out.print("Nom du film à rechercher : ");
        String recherche = scanner.nextLine();
        controleurFilm.rechercherEtAfficherFilms(recherche);
    }

    private static void voirNotifications() {
        System.out.println(couleur(BLEU, "\n🔔 MES NOTIFICATIONS"));
        controleurNotification.afficherNotificationsNonLues(utilisateurConnecte);
    }

    private static void voirOffresSpeciales() {
        System.out.println(couleur(BLEU, "\n🎁 OFFRES SPÉCIALES"));

        if (estEtudiant()) {
            System.out.println(couleur(VERT, "🎓 OFFRE ÉTUDIANT :"));
            System.out.println("  • 30% de réduction sur tous les billets");
            System.out.println("  • Pop-corn offert le mercredi");
        }

        System.out.println(couleur(JAUNE, "\n💎 OFFRE DU MOMENT :"));
        System.out.println("  • Forfait famille : 4 billets = prix de 3");
        System.out.println("  • Carte fidélité : 10ème séance gratuite");
    }

    // === FONCTIONS COMMUNES ===

    private static void afficherProfil() {
        effacerConsole();
        System.out.println(couleur(CYAN, "\n╔══════════════════════════════════════╗"));
        System.out.println(couleur(CYAN, "║            MON PROFIL               ║"));
        System.out.println(couleur(CYAN, "╚══════════════════════════════════════╝"));

        System.out.println(couleur(GRAS, "\n👤 Informations personnelles :"));
        System.out.println("  Nom : " + utilisateurConnecte.getNom());
        System.out.println("  Email : " + utilisateurConnecte.getEmail());
        System.out.println("  Type de compte : " + utilisateurConnecte.getProfil().getType());
        System.out.println("  Statut : " + (estAdmin() ? "Administrateur" : "Client"));

        if (estEtudiant()) {
            System.out.println(couleur(VERT, "  🎓 Statut étudiant : Actif (30% de réduction)"));
        }

        System.out.println(couleur(GRAS, "\n📊 Statistiques :"));
        // Ajouter des statistiques réelles
        List<com.cinema.Modele.Reservation> reservations = controleurReservation.getReservationsUtilisateur(utilisateurConnecte);
        System.out.println("  Réservations totales : " + reservations.size());

        // Options
        System.out.println(couleur(JAUNE, "\n📌 Options :"));
        System.out.println("  1. Modifier mon profil");
        System.out.println("  2. Changer mon mot de passe");
        System.out.println("  3. Historique complet");
        System.out.println("  0. Retour");

        System.out.print(couleur(JAUNE, "\n👉 Votre choix : "));
        int choix = lireEntier();
        // Implémentation des options
    }

    private static void deconnecter() {
        afficherMessageSucces("Déconnexion réussie. À bientôt " + utilisateurConnecte.getNom() + " !");
        utilisateurConnecte = null;
        pause(2);
    }

    // === UTILITAIRES ===

    private static boolean estAdmin() {
        return utilisateurConnecte != null &&
                utilisateurConnecte.getProfil().getType().equals("ADMIN");
    }

    private static boolean estEtudiant() {
        return utilisateurConnecte != null &&
                utilisateurConnecte.getProfil().getType().equals("ETUDIANT");
    }

    private static void effacerConsole() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    private static String couleur(String code, String texte) {
        return code + texte + RESET;
    }

    private static int lireEntier() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void afficherMessageSucces(String message) {
        System.out.println("\n" + couleur(VERT, "✅ " + message));
        pause(1);
    }

    private static void afficherMessageErreur(String message) {
        System.out.println("\n" + couleur(ROUGE, "❌ " + message));
        pause(1);
    }

    private static void pause(int secondes) {
        try {
            Thread.sleep(secondes * 1000);
        } catch (InterruptedException e) {
            // Ignorer
        }
    }

    private static void fermerSysteme() {
        System.out.println(couleur(JAUNE, "\n🔧 Fermeture du système..."));
        if (scanner != null) {
            scanner.close();
        }
        System.out.println(couleur(VERT, "✅ Système fermé proprement."));
    }

    // === CLASSES INTERNES (si elles n'existent pas) ===

    static class Reservation {
        private String id;
        private Utilisateur utilisateur;
        private double prixTotal;
        private String dateReservation;
        private String statut;

        public Reservation(String id, Utilisateur utilisateur, double prixTotal,
                           String dateReservation) {
            this.id = id;
            this.utilisateur = utilisateur;
            this.prixTotal = prixTotal;
            this.dateReservation = dateReservation;
            this.statut = "CONFIRME";
        }

        public String getId() { return id; }
        public Utilisateur getUtilisateur() { return utilisateur; }
        public double getPrixTotal() { return prixTotal; }
        public String getDateReservation() { return dateReservation; }
        public String getStatut() { return statut; }
    }
}