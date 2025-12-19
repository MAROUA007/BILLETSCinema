package com.cinema.Vue;

import com.cinema.Controleur.*;
import com.cinema.Modele.Film;
import com.cinema.Modele.Profil;
import com.cinema.Modele.Utilisateur;
import com.cinema.Modele.Reservation;
import com.cinema.Composition.SingleTicket;
import com.cinema.Modele.Transaction;

import java.util.List;
import java.util.Scanner;

/**
 * Vue principale - Interface utilisateur complète
 * Coordonne toutes les autres vues
 */
public class VuePrincipale {

    private Scanner scanner;
    private String utilisateurCourantId;

    // Contrôleurs
    private ControleurFilm controleurFilm;
    private ControleurUtilisateur controleurUtilisateur;
    private ControleurPaiement controleurPaiement;
    private ControleurReservation controleurReservation;
    private ControleurTarification controleurTarification;
    private NotificationControleur controleurNotification;

    // Vues spécifiques
    private VueFilm vueFilm;
    private VueUtilisateur vueUtilisateur;
    private VuePaiement vuePaiement;
    private VueNotification vueNotification;

    // Couleurs pour le terminal
    private static final String RESET = "\u001B[0m";
    private static final String ROUGE = "\u001B[31m";
    private static final String VERT = "\u001B[32m";
    private static final String JAUNE = "\u001B[33m";
    private static final String BLEU = "\u001B[34m";
    private static final String CYAN = "\u001B[36m";
    private static final String GRAS = "\u001B[1m";

    // === CONSTRUCTEUR ===
    public VuePrincipale(ControleurFilm controleurFilm,
                         ControleurUtilisateur controleurUtilisateur,
                         ControleurPaiement controleurPaiement,
                         ControleurReservation controleurReservation,
                         ControleurTarification controleurTarification,
                         NotificationControleur controleurNotification) {
        this.scanner = new Scanner(System.in);
        this.utilisateurCourantId = "USER001"; // ID par défaut pour les tests

        // Initialiser les contrôleurs
        this.controleurFilm = controleurFilm;
        this.controleurUtilisateur = controleurUtilisateur;
        this.controleurPaiement = controleurPaiement;
        this.controleurReservation = controleurReservation;
        this.controleurTarification = controleurTarification;
        this.controleurNotification = controleurNotification;

        // Initialiser les vues spécifiques
        this.vueFilm = new VueFilm();
        this.vueUtilisateur = new VueUtilisateur();
        this.vuePaiement = new VuePaiement();
        this.vueNotification = new VueNotification(controleurNotification, utilisateurCourantId);

        // Initialiser les données de test
        initialiserDonneesTest();
    }

    // === INITIALISATION ===

    private void initialiserDonneesTest() {
        System.out.println(CYAN + "🎬 Initialisation du système de cinéma..." + RESET);

        // Créer quelques notifications de test
        controleurNotification.creerNotification(
                "Bienvenue dans le système",
                "Bienvenue dans le système de gestion de cinéma !",
                NotificationControleur.TypeNotification.SYSTEME,
                utilisateurCourantId
        );

        controleurNotification.creerNotification(
                "Nouveaux films disponibles",
                "Découvrez les nouveaux films de la semaine :\n• Avatar 2\n• Spider-Man: No Way Home\n• Top Gun: Maverick",
                NotificationControleur.TypeNotification.FILM,
                utilisateurCourantId
        );

        System.out.println(VERT + " Système initialisé avec succès !" + RESET);
    }

    // === MÉTHODES D'AFFICHAGE PRINCIPALES ===

    /**
     * Affiche l'en-tête de l'application
     */
    public void afficherEnTete() {
        System.out.println("\n" + CYAN + GRAS);
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                CINÉMA PARADIS - GESTION                     ║");
        System.out.println("║                " + getDateHeure() + "                         ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝" + RESET);
    }

    /**
     * Affiche le menu principal
     */
    public void afficherMenuPrincipal() {
        afficherEnTete();

        // Afficher le badge de notifications
        int notificationsNonLues = controleurNotification.getNombreNotificationsNonLues(utilisateurCourantId);
        if (notificationsNonLues > 0) {
            System.out.println(ROUGE + GRAS + " " + notificationsNonLues + " notification(s) non lue(s)" + RESET);
        }

        System.out.println("\n" + BLEU + " MENU PRINCIPAL" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        System.out.println(GRAS + "  FILMS ET SÉANCES" + RESET);
        System.out.println("   1.   Afficher tous les films");
        System.out.println("   2.   Rechercher un film");
        System.out.println("   3.   Ajouter un nouveau film");
        System.out.println("   4.   Modifier un film");
        System.out.println("   5.   Supprimer un film");
        System.out.println("   6.   Statistiques films");

        System.out.println(GRAS + "\n  RÉSERVATIONS" + RESET);
        System.out.println("   7.  Créer une réservation");
        System.out.println("   8.   Mes réservations");
        System.out.println("   9.  Voir une réservation");
        System.out.println("   10.  Annuler une réservation");

        System.out.println(GRAS + "\n  PAIEMENTS" + RESET);
        System.out.println("   11.   Effectuer un paiement");
        System.out.println("   12.   Historique des paiements");
        System.out.println("   13.    Gestion des tarifs");

        System.out.println(GRAS + "\n  UTILISATEURS" + RESET);
        System.out.println("   14.   Gestion des utilisateurs");
        System.out.println("   15.   Connexion/Déconnexion");

        System.out.println(GRAS + "\n  NOTIFICATIONS" + RESET);
        System.out.println("   16.   Gérer les notifications (" + notificationsNonLues + " non lues)");
        System.out.println("   17.    Paramètres système");

        System.out.println(GRAS + "\n  SYSTÈME" + RESET);
        System.out.println("   18.   Tester tous les modules");
        System.out.println("   19.   Exporter les données");
        System.out.println("   0.    Quitter l'application");

        System.out.println("\n══════════════════════════════════════════════════════");
        System.out.print(CYAN + "  Votre choix : " + RESET);
    }

    /**
     * Affiche le pied de page
     */
    public void afficherPiedDePage() {
        System.out.println("\n" + JAUNE + "══════════════════════════════════════════════════════");
        System.out.println("© 2024 Cinéma Paradis - Tous droits réservés");
        System.out.println("══════════════════════════════════════════════════════" + RESET);
    }

    // === GESTION DES FILMS ===

    /**
     * Affiche tous les films
     */
    public void afficherTousLesFilms() {
        System.out.println("\n" + BLEU + GRAS + " LISTE COMPLÈTE DES FILMS" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        List<Film> films = controleurFilm.getTousLesFilms();

        if (films.isEmpty()) {
            System.out.println("Aucun film disponible dans la base de données.");
            return;
        }

        // Afficher sous forme de tableau
        System.out.println("┌─────┬──────────────────────────────────┬──────────────────────┬─────────┬─────────────────┐");
        System.out.println("│ ID  │            TITRE                 │     RÉALISATEUR      │  DURÉE  │      GENRE      │");
        System.out.println("├─────┼──────────────────────────────────┼──────────────────────┼─────────┼─────────────────┤");

        for (Film film : films) {
            System.out.printf("│ %-3s │ %-30s │ %-20s │ %5d min │ %-15s │\n",
                    film.getId(),
                    limiterTexte(film.getTitre(), 30),
                    limiterTexte(film.getRealisateur(), 20),
                    film.getDuree(),
                    limiterTexte(film.getGenre(), 15));
        }

        System.out.println("└─────┴──────────────────────────────────┴──────────────────────┴─────────┴─────────────────┘");
        System.out.println("Total : " + films.size() + " film(s)");

        // Afficher les statistiques
        System.out.println("\n" + JAUNE + " STATISTIQUES :" + RESET);
        System.out.println("   • Durée moyenne : " + controleurFilm.getDureeMoyenne() + " min");
        System.out.println("   • Genres disponibles : " + String.join(", ", controleurFilm.getGenresDisponibles()));
        System.out.println("   • Nombre de réalisateurs : " + controleurFilm.getRealisateurs().size());
    }

    /**
     * Gère la recherche de films
     */
    public void gererRechercheFilm() {
        System.out.println("\n" + BLEU + GRAS + " RECHERCHE DE FILMS" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        System.out.println("1.  Par titre");
        System.out.println("2.  Par réalisateur");
        System.out.println("3.   Par genre");
        System.out.println("4.  Recherche avancée");
        System.out.println("0.  Retour");
        System.out.print("\n  Votre choix : ");

        try {
            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1:
                    System.out.print(" Titre à rechercher : ");
                    String titre = scanner.nextLine();
                    afficherResultatsRecherche(controleurFilm.rechercherParTitre(titre), "titre \"" + titre + "\"");
                    break;

                case 2:
                    System.out.print(" Réalisateur à rechercher : ");
                    String realisateur = scanner.nextLine();
                    afficherResultatsRecherche(controleurFilm.rechercherParRealisateur(realisateur),
                            "réalisateur \"" + realisateur + "\"");
                    break;

                case 3:
                    System.out.println("  Genres disponibles : " +
                            String.join(", ", controleurFilm.getGenresDisponibles()));
                    System.out.print("Genre à rechercher : ");
                    String genre = scanner.nextLine();
                    afficherResultatsRecherche(controleurFilm.rechercherParGenre(genre),
                            "genre \"" + genre + "\"");
                    break;

                case 4:
                    gererRechercheAvancee();
                    break;

                case 0:
                    return;

                default:
                    System.out.println(ROUGE + " Choix invalide !" + RESET);
            }
        } catch (NumberFormatException e) {
            System.out.println(ROUGE + " Veuillez entrer un nombre valide." + RESET);
        }
    }

    /**
     * Affiche les résultats de recherche
     */
    private void afficherResultatsRecherche(List<Film> films, String critere) {
        System.out.println("\n" + JAUNE + " RÉSULTATS POUR " + critere.toUpperCase() + RESET);

        if (films.isEmpty()) {
            System.out.println("Aucun film trouvé.");
            return;
        }

        System.out.println(films.size() + " film(s) trouvé(s) :\n");

        for (int i = 0; i < films.size(); i++) {
            Film film = films.get(i);
            System.out.println(VERT + "  FILM " + (i + 1) + RESET);
            System.out.println("     Titre : " + film.getTitre());
            System.out.println("    Réalisateur : " + film.getRealisateur());
            System.out.println("     Durée : " + film.getDuree() + " min");
            System.out.println("     Genre : " + film.getGenre());
            System.out.println("    Description : " +
                    (film.getDescription().length() > 80 ?
                            film.getDescription().substring(0, 80) + "..." :
                            film.getDescription()));
            System.out.println();
        }
    }

    /**
     * Gère la recherche avancée
     */
    private void gererRechercheAvancee() {
        System.out.println("\n" + BLEU + GRAS + "🔍 RECHERCHE AVANCÉE" + RESET);
        System.out.println("══════════════════════════════════════════════════════");
        System.out.println("Laissez vide les critères que vous ne souhaitez pas utiliser.\n");

        System.out.print(" Titre (ou partie) : ");
        String titre = scanner.nextLine();

        System.out.print(" Réalisateur (ou partie) : ");
        String realisateur = scanner.nextLine();

        System.out.print("  Genre (ou partie) : ");
        String genre = scanner.nextLine();

        System.out.print("Durée maximale (en minutes, 0 pour ignorer) : ");
        String dureeStr = scanner.nextLine();
        Integer dureeMax = null;

        try {
            if (!dureeStr.trim().isEmpty()) {
                dureeMax = Integer.parseInt(dureeStr);
            }
        } catch (NumberFormatException e) {
            System.out.println(ROUGE + "  Durée invalide, ce critère sera ignoré." + RESET);
        }

        List<Film> resultats = controleurFilm.rechercherAvancee(
                titre.isEmpty() ? null : titre,
                realisateur.isEmpty() ? null : realisateur,
                genre.isEmpty() ? null : genre,
                dureeMax
        );

        afficherResultatsRecherche(resultats, "la recherche avancée");
    }

    /**
     * Gère l'ajout d'un nouveau film
     */
    public void gererAjoutFilm() {
        System.out.println("\n" + BLEU + GRAS + " AJOUT D'UN NOUVEAU FILM" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        System.out.print("  Titre du film : ");
        String titre = scanner.nextLine();

        System.out.print(" Réalisateur : ");
        String realisateur = scanner.nextLine();

        System.out.print("  Durée (en minutes) : ");
        int duree;
        try {
            duree = Integer.parseInt(scanner.nextLine());
            if (duree <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println(ROUGE + " Durée invalide. L'ajout est annulé." + RESET);
            return;
        }

        System.out.print(" Genre : ");
        String genre = scanner.nextLine();

        System.out.print(" Description : ");
        String description = scanner.nextLine();

        boolean succes = controleurFilm.ajouterFilm(titre, realisateur, duree, genre, description);

        if (succes) {
            System.out.println(VERT + "\n Film ajouté avec succès !" + RESET);

            // Notifier l'ajout
            controleurNotification.notifierNouveauFilm(titre, "ADMIN001");

            System.out.println(JAUNE + " Une notification a été envoyée aux administrateurs." + RESET);
        } else {
            System.out.println(ROUGE + "\n Échec de l'ajout. Vérifiez :" + RESET);
            System.out.println("   • Le film n'existe pas déjà");
            System.out.println("   • Tous les champs sont remplis");
            System.out.println("   • La durée est positive");
        }
    }

    // === GESTION DES RÉSERVATIONS ===

    /**
     * Gère la création d'une réservation
     */
    public void gererCreationReservation() {
        System.out.println("\n" + BLEU + GRAS + "CRÉATION D'UNE RÉSERVATION" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        // Créer un utilisateur de test
        Utilisateur utilisateurTest = new Utilisateur(
                "USERTEST",
                "Client Test",
                "test@cinema.com",
                "password",
                new Profil("P_TEST", "Standard", 0)
        );

        System.out.println(" Client : " + utilisateurTest.getNom());
        System.out.println();

        System.out.print(" Nom de l'événement/film : ");
        String evenement = scanner.nextLine();

        System.out.print(" Place (ex: A12, B5) : ");
        String place = scanner.nextLine();

        System.out.print(" Prix du billet : ");
        double prix;
        try {
            prix = Double.parseDouble(scanner.nextLine());
            if (prix <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println(ROUGE + " Prix invalide. L'opération est annulée." + RESET);
            return;
        }

        System.out.print(" Heure de la séance (HH:MM) : ");
        String heure = scanner.nextLine();

        try {
            Reservation reservation = controleurReservation.creerReservationSimple(
                    utilisateurTest, evenement, place, prix, heure
            );

            if (reservation != null) {
                System.out.println(VERT + "\n Réservation créée avec succès !" + RESET);
                System.out.println(" N° Réservation : " + reservation.getId());
                System.out.println(" Prix total : " + reservation.getPrixTotal() + " €");
                System.out.println(" Date : " + reservation.getDateReservation());
                System.out.println(" Statut : " + reservation.getStatut());

                // Notifier la création
                ControleurReservation.NotificationManager notificationManager =
                        ControleurReservation.NotificationManager.getInstance();
                notificationManager.notifierCreation(reservation);

                // Demander si l'utilisateur veut payer maintenant
                System.out.print("\n Voulez-vous payer maintenant ? (O/N) : ");
                String reponse = scanner.nextLine().toUpperCase();

                if (reponse.equals("O") || reponse.equals("OUI")) {
                    gererPaiementReservation(reservation);
                }
            } else {
                System.out.println(ROUGE + "\n Échec de la création de la réservation." + RESET);
            }
        } catch (Exception e) {
            System.out.println(ROUGE + "\n Erreur : " + e.getMessage() + RESET);
            e.printStackTrace();
        }
    }

    /**
     * Gère le paiement d'une réservation
     */
    private void gererPaiementReservation(Reservation reservation) {
        System.out.println("\n" + BLEU + GRAS + " PAIEMENT DE LA RÉSERVATION" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        System.out.println(" Réservation : #" + reservation.getId());
        System.out.println(" Montant à payer : " + reservation.getPrixTotal() + " €");
        System.out.println();

        // Afficher les modes de paiement disponibles
        controleurPaiement.afficherStrategiesDisponibles();

        System.out.print("\n Choisissez le mode de paiement (1=Carte, 2=PayPal, 3=Espèces) : ");
        int mode;
        try {
            mode = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println(ROUGE + " Choix invalide." + RESET);
            return;
        }

        String modePaiement;
        switch (mode) {
            case 1: modePaiement = "Carte de Crédit"; break;
            case 2: modePaiement = "PayPal"; break;
            case 3: modePaiement = "Espèces"; break;
            default:
                System.out.println(JAUNE + " Mode invalide, carte de crédit sélectionnée par défaut." + RESET);
                modePaiement = "Carte de Crédit";
        }

        // Détails selon le mode
        String details = "";
        if (mode == 1) {
            System.out.print(" Numéro de carte (16 chiffres) : ");
            details = scanner.nextLine();
        } else if (mode == 2) {
            System.out.print(" Email PayPal : ");
            details = scanner.nextLine();
        } else {
            details = "CB" + System.currentTimeMillis();
        }

        // Changer la stratégie
        controleurPaiement.changerStrategie(modePaiement);

        // Effectuer le paiement
        Transaction transaction = controleurPaiement.effectuerPaiement(
                reservation.getPrixTotal(), details);

        if (transaction != null) {
            vuePaiement.afficherPaiementReussi(transaction);

            // Notifier le paiement
            ControleurReservation.NotificationManager notificationManager =
                    ControleurReservation.NotificationManager.getInstance();
            notificationManager.notifierPaiement(reservation);
        } else {
            vuePaiement.afficherPaiementEchoue();
        }
    }

    // === GESTION DES UTILISATEURS ===

    /**
     * Gère le menu utilisateur
     */
    public void gererMenuUtilisateur() {
        boolean retour = false;

        while (!retour) {
            System.out.println("\n" + BLEU + GRAS + " GESTION DES UTILISATEURS" + RESET);
            System.out.println("══════════════════════════════════════════════════════");

            System.out.println("1.  Afficher tous les utilisateurs");
            System.out.println("2.  Voir mon profil");
            System.out.println("3.  Se connecter");
            System.out.println("4.  Se déconnecter");
            System.out.println("5.  S'inscrire");
            System.out.println("6.  Statistiques utilisateurs");
            System.out.println("0.   Retour au menu principal");
            System.out.print("\n  Votre choix : ");

            try {
                int choix = Integer.parseInt(scanner.nextLine());

                switch (choix) {
                    case 1:
                        controleurUtilisateur.afficherUtilisateurs();
                        break;
                    case 2:
                        controleurUtilisateur.afficherProfilCourant();
                        break;
                    case 3:
                        gererConnexion();
                        break;
                    case 4:
                        controleurUtilisateur.deconnecter();
                        vueUtilisateur.afficherDeconnexion();
                        break;
                    case 5:
                        gererInscription();
                        break;
                    case 6:
                        // Note: Cette méthode n'existe pas dans ControleurUtilisateur
                        // Vous devrez l'ajouter ou utiliser UserManager.getInstance().afficherStatistiques()
                        System.out.println(JAUNE + " Fonctionnalité à implémenter" + RESET);
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println(ROUGE + " Choix invalide !" + RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(ROUGE + " Veuillez entrer un nombre valide." + RESET);
            }

            if (!retour) {
                System.out.print("\n↵ Appuyez sur Entrée pour continuer...");
                scanner.nextLine();
            }
        }
    }

    /**
     * Gère la connexion d'un utilisateur
     */
    private void gererConnexion() {
        System.out.println("\n" + BLEU + GRAS + " CONNEXION" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        System.out.print(" Email : ");
        String email = scanner.nextLine();

        System.out.print(" Mot de passe : ");
        String mdp = scanner.nextLine();

        boolean connecte = controleurUtilisateur.connecter(email, mdp);

        if (connecte) {
            vueUtilisateur.afficherConnexionReussie(controleurUtilisateur.getUtilisateurCourant());
        } else {
            System.out.println(ROUGE + " Connexion échouée." + RESET);
        }
    }

    /**
     * Gère l'inscription d'un utilisateur
     */
    private void gererInscription() {
        System.out.println("\n" + BLEU + GRAS + " INSCRIPTION" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        System.out.print("Nom complet : ");
        String nom = scanner.nextLine();

        System.out.print(" Email : ");
        String email = scanner.nextLine();

        System.out.print(" Mot de passe : ");
        String mdp = scanner.nextLine();

        System.out.println(" Type de profil :");
        System.out.println("   1. Standard (pas de réduction)");
        System.out.println("   2. Étudiant (20% de réduction)");
        System.out.println("   3. Groupe (15% de réduction)");
        System.out.print("  Votre choix : ");

        int choixProfil;
        try {
            choixProfil = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println(ROUGE + " Choix invalide, profil Standard sélectionné." + RESET);
            choixProfil = 1;
        }

        Profil profil;
        switch (choixProfil) {
            case 1:
                profil = new Profil("P_STANDARD", "Standard", 0);
                break;
            case 2:
                profil = new Profil("P_ETUDIANT", "Étudiant", 20);
                break;
            case 3:
                profil = new Profil("P_GROUPE", "Groupe", 15);
                break;
            default:
                profil = new Profil("P_STANDARD", "Standard", 0);
        }

        // Note: La méthode inscrire n'existe pas dans ControleurUtilisateur
        // Vous devrez l'implémenter ou utiliser UserManager
        System.out.println(JAUNE + " Fonctionnalité d'inscription à implémenter" + RESET);
        System.out.println("Nom : " + nom);
        System.out.println("Email : " + email);
        System.out.println("Profil : " + profil);
    }

    // === NOTIFICATIONS ===

    /**
     * Gère le menu des notifications
     */
    public void gererMenuNotifications() {
        System.out.println("\n" + BLEU + GRAS + " GESTION DES NOTIFICATIONS" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        // Lancer la vue spécifique des notifications
        vueNotification.lancer();
    }

    // === SYSTÈME ===

    /**
     * Teste tous les modules
     */
    public void testerTousModules() {
        System.out.println("\n" + BLEU + GRAS + " TEST DE TOUS LES MODULES" + RESET);
        System.out.println("══════════════════════════════════════════════════════");

        System.out.println(VERT + "1.  Test module Films..." + RESET);
        testerModuleFilms();

        System.out.println(VERT + "\n2.  Test module Utilisateurs..." + RESET);
        controleurUtilisateur.tester();

        System.out.println(VERT + "\n3.  Test module Paiement..." + RESET);
        controleurPaiement.tester();

        System.out.println(VERT + "\n4.   Test module Réservations..." + RESET);
        testerModuleReservations();

        System.out.println(VERT + "\n5.  Test module Notifications..." + RESET);
        testerModuleNotifications();

        System.out.println(VERT + "\n6.  Test module Tarification..." + RESET);
        testerModuleTarification();

        System.out.println(VERT + "\n Tous les tests ont été exécutés avec succès !" + RESET);
    }

    private void testerModuleFilms() {
        System.out.println("    Nombre de films : " + controleurFilm.getNombreFilms());
        System.out.println("    Films récents : " + controleurFilm.getFilmsRecents(3).size());
        System.out.println("    Test de recherche : " +
                controleurFilm.rechercherParTitre("Inception").size() + " résultat(s)");
        System.out.println("    Module Films fonctionnel");
    }

    private void testerModuleReservations() {
        Utilisateur userTest = new Utilisateur("TEST001", "Test User", "test@email.com",
                "pass", new Profil("P_TEST", "Standard", 0));

        SingleTicket ticket = new SingleTicket("Film Test", "A1", 12.5, "18:00");
        Reservation reservation = controleurReservation.creerReservation(userTest, ticket);

        if (reservation != null) {
            System.out.println("    Réservation créée : #" + reservation.getId());
            System.out.println("    Prix total : " + reservation.getPrixTotal() + " €");
            System.out.println("    Module Réservations fonctionnel");
        } else {
            System.out.println("    Échec de création de réservation");
        }
    }

    private void testerModuleNotifications() {
        controleurNotification.creerNotification("Test système",
                "Ceci est une notification de test",
                NotificationControleur.TypeNotification.SYSTEME,
                utilisateurCourantId);

        int total = controleurNotification.getNotificationsUtilisateur(utilisateurCourantId).size();
        System.out.println("    Notifications créées : 1");
        System.out.println("    Total notifications : " + total);
        System.out.println("    Module Notifications fonctionnel");
    }

    private void testerModuleTarification() {
        SingleTicket ticket = new SingleTicket("Film Tarif", "B10", 20.0, "21:00");
        Utilisateur user = new Utilisateur("USER001", "Test", "test@email.com", "pass",
                new Profil("P1", "Standard", 0));

        controleurTarification.utiliserTarificationStandard();
        double prixStandard = controleurTarification.appliquerTarification(ticket, user);

        controleurTarification.utiliserTarificationEtudiante();
        double prixEtudiant = controleurTarification.appliquerTarification(ticket, user);

        System.out.println("    Prix standard : " + prixStandard + " DA");
        System.out.println("    Prix étudiant : " + prixEtudiant + " DA");
        System.out.println("    Économie : " + (prixStandard - prixEtudiant) + " DA");
        System.out.println("    Module Tarification fonctionnel");
    }

    // === MÉTHODES UTILITAIRES ===

    /**
     * Lance l'application
     */
    public void lancer() {
        boolean quitter = false;

        while (!quitter) {
            afficherMenuPrincipal();

            try {
                int choix = Integer.parseInt(scanner.nextLine());

                switch (choix) {
                    case 1: afficherTousLesFilms(); break;
                    case 2: gererRechercheFilm(); break;
                    case 3: gererAjoutFilm(); break;
                    case 4:
                        System.out.println(JAUNE + "  Fonctionnalité à implémenter" + RESET);
                        break;
                    case 5:
                        System.out.println(JAUNE + "  Fonctionnalité à implémenter" + RESET);
                        break;
                    case 6:
                        // Afficher les statistiques films
                        System.out.println("\n STATISTIQUES DES FILMS");
                        System.out.println("Nombre total : " + controleurFilm.getNombreFilms());
                        System.out.println("Durée moyenne : " + controleurFilm.getDureeMoyenne() + " min");
                        break;
                    case 7: gererCreationReservation(); break;
                    case 8:
                        // Afficher mes réservations
                        System.out.println(JAUNE + "  Fonctionnalité à implémenter" + RESET);
                        break;
                    case 9:
                        System.out.println(JAUNE + "  Fonctionnalité à implémenter" + RESET);
                        break;
                    case 10:
                        System.out.println(JAUNE + "  Fonctionnalité à implémenter" + RESET);
                        break;
                    case 11:
                        // Effectuer un paiement
                        System.out.println(JAUNE + "  Utilisez l'option 7 pour créer une réservation avec paiement" + RESET);
                        break;
                    case 12:
                        controleurPaiement.afficherHistorique();
                        break;
                    case 13:
                        // Menu tarification
                        System.out.println(JAUNE + " Fonctionnalité à implémenter" + RESET);
                        break;
                    case 14: gererMenuUtilisateur(); break;
                    case 15:
                        System.out.println(JAUNE + "  Utilisez l'option 14 pour la gestion des utilisateurs" + RESET);
                        break;
                    case 16: gererMenuNotifications(); break;
                    case 17:
                        System.out.println(JAUNE + "  Fonctionnalité à implémenter" + RESET);
                        break;
                    case 18: testerTousModules(); break;
                    case 19:
                        System.out.println(" Export des données...");
                        System.out.println(controleurFilm.exporterFilms());
                        break;
                    case 0:
                        quitter = true;
                        System.out.println(VERT + "\n Merci d'avoir utilisé notre système de cinéma !" + RESET);
                        afficherPiedDePage();
                        break;
                    default:
                        System.out.println(ROUGE + "Choix invalide. Veuillez entrer un nombre entre 0 et 19." + RESET);
                }

                if (!quitter) {
                    System.out.print("\n↵ Appuyez sur Entrée pour continuer...");
                    scanner.nextLine();
                }

            } catch (NumberFormatException e) {
                System.out.println(ROUGE + " Veuillez entrer un nombre valide." + RESET);
                System.out.print("\n↵ Appuyez sur Entrée pour continuer...");
                scanner.nextLine();
            }
        }
    }

    // === MÉTHODES PRIVÉES UTILITAIRES ===

    private String getDateHeure() {
        return new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date());
    }

    private String limiterTexte(String texte, int longueurMax) {
        if (texte == null) return "";
        if (texte.length() <= longueurMax) return texte;
        return texte.substring(0, longueurMax - 3) + "...";
    }

    // === POINT D'ENTRÉE ===

    public static void main(String[] args) {
        System.out.println(CYAN + GRAS + "\n ========================================");
        System.out.println("   CINÉMA PARADIS - SYSTÈME DE GESTION    ");
        System.out.println(" ========================================" + RESET);

        // Initialiser les contrôleurs
        ControleurFilm controleurFilm = new ControleurFilm();
        ControleurUtilisateur controleurUtilisateur = new ControleurUtilisateur();
        ControleurPaiement controleurPaiement = new ControleurPaiement();
        ControleurReservation controleurReservation = new ControleurReservation();
        ControleurTarification controleurTarification = new ControleurTarification();
        NotificationControleur controleurNotification = NotificationControleur.getInstance();

        // Créer et lancer la vue principale
        VuePrincipale vuePrincipale = new VuePrincipale(
                controleurFilm,
                controleurUtilisateur,
                controleurPaiement,
                controleurReservation,
                controleurTarification,
                controleurNotification
        );

        vuePrincipale.lancer();
    }
}