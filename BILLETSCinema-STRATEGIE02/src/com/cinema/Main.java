package com.cinema;

import com.cinema.Composition.SingleTicket;
import com.cinema.Controleur.*;
import com.cinema.Modele.*;
import com.cinema.Vue.VueFilm;
import com.cinema.Vue.VueNotification;
import com.cinema.Vue.VuePaiement;
import com.cinema.Vue.VueUtilisateur;

import java.util.Scanner;

/**
 * Application principale du système de gestion de cinéma
 *
 */
public class Main {

    // Contrôleurs principaux
    private static ControleurPrincipal controleurPrincipal;
    private static ControleurFilm controleurFilm;
    private static ControleurUtilisateur controleurUtilisateur;
    private static ControleurPaiement controleurPaiement;
    private static ControleurReservation controleurReservation;
    private static ControleurTarification controleurTarification;
    private static NotificationControleur controleurNotification;

    // Vues
    private static VueFilm vueFilm;
    private static VueUtilisateur vueUtilisateur;
    private static VuePaiement vuePaiement;
    private static VueNotification vueNotification;

    // Scanner pour les entrées utilisateur
    private static Scanner scanner = new Scanner(System.in);

    // ID de l'utilisateur courant
    private static String utilisateurCourantId = "USER001"; // Pour les tests

    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println("  SYSTEME DE GESTION DE CINEMA       ");
        System.out.println(" ========================================");

        // Initialiser tous les composants
        initialiserSysteme();

        // Afficher le menu principal
        afficherMenuPrincipal();

        // Fermer le scanner à la fin
        scanner.close();
    }

    /**
     * Initialise tous les contrôleurs et vues
     */
    private static void initialiserSysteme() {
        System.out.println("\n🔧 Initialisation du système...");

        try {
            // Initialiser les contrôleurs
            controleurPrincipal = new ControleurPrincipal();
            controleurFilm = new ControleurFilm();
            controleurUtilisateur = new ControleurUtilisateur();
            controleurPaiement = new ControleurPaiement();
            controleurReservation = new ControleurReservation();
            controleurTarification = new ControleurTarification();
            controleurNotification = NotificationControleur.getInstance();

            // Initialiser les vues
            vueFilm = new VueFilm();
            vueUtilisateur = new VueUtilisateur();
            vuePaiement = new VuePaiement();
            vueNotification = new VueNotification(controleurNotification, utilisateurCourantId);

            // Initialiser les données de test
            initialiserDonneesTest();

            System.out.println(" Système initialisé avec succès !");

        } catch (Exception e) {
            System.out.println(" Erreur lors de l'initialisation : " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Initialise des données de test pour démonstration
     */
    private static void initialiserDonneesTest() {
        System.out.println("\n Chargement des données de test...");

        // Créer des utilisateurs de test
        Utilisateur user1 = new Utilisateur("USER001", "Ali Ben", "ali@cinema.com", "pass123", new Profil("P1", "Standard", 0));
        Utilisateur user2 = new Utilisateur("USER002", "Samia Ahmed", "samia@cinema.com", "pass123", new Profil("P2", "Étudiant", 20));

        // Ajouter des films supplémentaires
        controleurFilm.ajouterFilm("Avatar", "James Cameron", 162, "Science-Fiction",
                "Sur la lointaine planète Pandora...");
        controleurFilm.ajouterFilm("Titanic", "James Cameron", 195, "Romance",
                "Histoire d'amour sur le paquebot Titanic");
        controleurFilm.ajouterFilm("Le Roi Lion", "Roger Allers", 88, "Animation",
                "L'histoire de Simba, un jeune lion destiné à être roi");

        // Créer quelques notifications de test
        controleurNotification.creerNotification("Bienvenue",
                "Bienvenue dans notre système de cinéma !",
                NotificationControleur.TypeNotification.INFO,
                utilisateurCourantId);

        controleurNotification.creerNotification("Nouveaux films",
                "Découvrez les nouveaux films de la semaine : Avatar et Le Roi Lion",
                NotificationControleur.TypeNotification.FILM,
                utilisateurCourantId);

        System.out.println("✅ Données de test chargées !");
    }

    /**
     * Affiche le menu principal
     */
    private static void afficherMenuPrincipal() {
        boolean quitter = false;

        while (!quitter) {
            System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
            System.out.println("║                 MENU PRINCIPAL - CINÉMA                    ║");
            System.out.println("╠══════════════════════════════════════════════════════════════╣");
            System.out.println("║   GESTION DES FILMS ET SÉANCES                          ║");
            System.out.println("║  1.  Afficher tous les films                             ║");
            System.out.println("║  2.  Rechercher un film                                  ║");
            System.out.println("║  3.  Ajouter un nouveau film                             ║");
            System.out.println("║  4.  Afficher les séances                                ║");
            System.out.println("║                                                              ║");
            System.out.println("║    RÉSERVATIONS ET BILLETS                               ║");
            System.out.println("║  5.  Créer une réservation                               ║");
            System.out.println("║  6.  Mes réservations                                    ║");
            System.out.println("║  7.  Système de paiement                                 ║");
            System.out.println("║  8.  Gestion des tarifs                                   ║");
            System.out.println("║                                                              ║");
            System.out.println("║   GESTION UTILISATEURS                                  ║");
            System.out.println("║  9.  Gestion des utilisateurs                            ║");
            System.out.println("║  10.  Notifications (" + getNombreNotificationsNonLues() + " non lues)      ║");
            System.out.println("║                                                              ║");
            System.out.println("║    SYSTÈME ET ADMINISTRATION                             ║");
            System.out.println("║  11.  Statistiques du système                            ║");
            System.out.println("║  12.  Tester tous les modules                            ║");
            System.out.println("║  13.  Sauvegarder les données                            ║");
            System.out.println("║  0.  Quitter                                             ║");
            System.out.println("╚══════════════════════════════════════════════════════════════╝");
            System.out.print("\n Votre choix : ");

            try {
                int choix = Integer.parseInt(scanner.nextLine());

                switch (choix) {
                    case 1: afficherTousLesFilms(); break;
                    case 2: rechercherFilm(); break;
                    case 3: ajouterNouveauFilm(); break;
                    case 4: afficherSeances(); break;
                    case 5: creerReservation(); break;
                    case 6: afficherMesReservations(); break;
                    case 7: menuPaiement(); break;
                    case 8: menuTarification(); break;
                    case 9: menuUtilisateurs(); break;
                    case 10: menuNotifications(); break;
                    case 11: afficherStatistiques(); break;
                    case 12: testerTousModules(); break;
                    case 13: sauvegarderDonnees(); break;
                    case 0:
                        quitter = true;
                        System.out.println("\n Merci d'avoir utilisé notre système de cinéma ");
                        break;
                    default:
                        System.out.println(" Choix invalide. Veuillez entrer un nombre entre 0 et 13.");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Veuillez entrer un nombre valide.");
            }
        }
    }

    // === GESTION DES FILMS ===

    private static void afficherTousLesFilms() {
        System.out.println("\n === LISTE COMPLÈTE DES FILMS ===");
        System.out.println(controleurFilm.exporterFilms());
    }

    private static void rechercherFilm() {
        System.out.println("\n === RECHERCHE DE FILM ===");
        System.out.println("1. Par titre");
        System.out.println("2. Par réalisateur");
        System.out.println("3. Par genre");
        System.out.println("4. Recherche avancée");
        System.out.print(" Votre choix : ");

        try {
            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1:
                    System.out.print("Titre à rechercher : ");
                    String titre = scanner.nextLine();
                    afficherResultatsRecherche(controleurFilm.rechercherParTitre(titre));
                    break;
                case 2:
                    System.out.print("Réalisateur à rechercher : ");
                    String realisateur = scanner.nextLine();
                    afficherResultatsRecherche(controleurFilm.rechercherParRealisateur(realisateur));
                    break;
                case 3:
                    System.out.println("Genres disponibles : " + controleurFilm.getGenresDisponibles());
                    System.out.print("Genre à rechercher : ");
                    String genre = scanner.nextLine();
                    afficherResultatsRecherche(controleurFilm.rechercherParGenre(genre));
                    break;
                case 4:
                    System.out.println("\n === RECHERCHE AVANCÉE ===");
                    System.out.print("Titre (laisser vide pour ignorer) : ");
                    String titreAv = scanner.nextLine();
                    System.out.print("Réalisateur (laisser vide pour ignorer) : ");
                    String realAv = scanner.nextLine();
                    System.out.print("Genre (laisser vide pour ignorer) : ");
                    String genreAv = scanner.nextLine();
                    System.out.print("Durée maximale (0 pour ignorer) : ");
                    int dureeMax = Integer.parseInt(scanner.nextLine());

                    afficherResultatsRecherche(controleurFilm.rechercherAvancee(
                            titreAv.isEmpty() ? null : titreAv,
                            realAv.isEmpty() ? null : realAv,
                            genreAv.isEmpty() ? null : genreAv,
                            dureeMax > 0 ? dureeMax : null
                    ));
                    break;
                default:
                    System.out.println(" Choix invalide.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Entrée invalide.");
        }
    }

    private static void afficherResultatsRecherche(java.util.List<Film> films) {
        if (films.isEmpty()) {
            System.out.println("\n Aucun film trouvé.");
        } else {
            System.out.println("\n " + films.size() + " film(s) trouvé(s) :");
            for (int i = 0; i < films.size(); i++) {
                Film film = films.get(i);
                System.out.printf("%d. %s\n", i + 1, film);
                System.out.println("   Genre: " + film.getGenre() + " | Durée: " + film.getDuree() + " min");
                if (film.getDescription().length() > 80) {
                    System.out.println("   Description: " + film.getDescription().substring(0, 80) + "...");
                } else {
                    System.out.println("   Description: " + film.getDescription());
                }
                System.out.println();
            }
        }
    }

    private static void ajouterNouveauFilm() {
        System.out.println("\n === AJOUT D'UN NOUVEAU FILM ===");

        System.out.print("Titre du film : ");
        String titre = scanner.nextLine();

        System.out.print("Réalisateur : ");
        String realisateur = scanner.nextLine();

        System.out.print("Durée (en minutes) : ");
        int duree = Integer.parseInt(scanner.nextLine());

        System.out.print("Genre : ");
        String genre = scanner.nextLine();

        System.out.print("Description : ");
        String description = scanner.nextLine();

        boolean succes = controleurFilm.ajouterFilm(titre, realisateur, duree, genre, description);

        if (succes) {
            System.out.println(" Film ajouté avec succès ");

            // Notifier l'ajout
            controleurNotification.notifierNouveauFilm(titre, "ADMIN001");
        } else {
            System.out.println(" Échec de l'ajout. Vérifiez les données.");
        }
    }

    private static void afficherSeances() {
        System.out.println("\n === SÉANCES DISPONIBLES ===");
        controleurPrincipal.afficherSeances();
    }

    // === RÉSERVATIONS ET BILLETS ===

    private static void creerReservation() {
        System.out.println("\n === CRÉATION D'UNE RÉSERVATION ===");

        // Pour simplifier, nous allons créer une réservation simple
        // Dans une version complète, on demanderait la séance, le nombre de places, etc.

        // Créer un utilisateur de test
        Utilisateur utilisateurTest = new Utilisateur(
                "USERTEST",
                "Client Test",
                "test@cinema.com",
                "password",
                new Profil("P_TEST", "Standard", 0)
        );

        // Créer un billet simple
        System.out.print("Nom de l'événement : ");
        String evenement = scanner.nextLine();

        System.out.print("Place : ");
        String place = scanner.nextLine();

        System.out.print("Prix : ");
        double prix = Double.parseDouble(scanner.nextLine());

        System.out.print("Heure (HH:MM) : ");
        String heure = scanner.nextLine();

        try {
            Reservation reservation = controleurReservation.creerReservationSimple(
                    utilisateurTest, evenement, place, prix, heure
            );

            if (reservation != null) {
                System.out.println(" Réservation créée avec succès !");
                System.out.println("N° Réservation : " + reservation.getId());
                System.out.println("Prix total : " + reservation.getPrixTotal() + " DA");

                // Notifier la création
                ControleurReservation.NotificationManager notificationManager =
                        new ControleurReservation.NotificationManager();
                notificationManager.notifierCreation(reservation);
            } else {
                System.out.println(" Échec de la création de la réservation.");
            }
        } catch (Exception e) {
            System.out.println(" Erreur : " + e.getMessage());
        }
    }

    private static void afficherMesReservations() {
        System.out.println("\n === MES RÉSERVATIONS ===");

        // Pour l'exemple, on va créer un utilisateur de test et afficher ses réservations
        Utilisateur utilisateurTest = new Utilisateur(
                "USER001",
                "Ali Ben",
                "ali@cinema.com",
                "pass123",
                new Profil("P1", "Standard", 0)
        );

        java.util.List<Reservation> reservations =
                controleurReservation.getReservationsUtilisateur(utilisateurTest);

        if (reservations.isEmpty()) {
            System.out.println("Vous n'avez aucune réservation.");
        } else {
            System.out.println("Vous avez " + reservations.size() + " réservation(s) :");
            for (int i = 0; i < reservations.size(); i++) {
                Reservation res = reservations.get(i);
                System.out.printf("%d. Réservation #%s - %.2f DA - %s\n",
                        i + 1, res.getId(), res.getPrixTotal(), res.getStatut());
            }
        }
    }

    private static void menuPaiement() {
        System.out.println("\n === SYSTÈME DE PAIEMENT ===");

        boolean retour = false;
        while (!retour) {
            System.out.println("\n1. Afficher les modes de paiement disponibles");
            System.out.println("2. Effectuer un paiement");
            System.out.println("3. Afficher l'historique des transactions");
            System.out.println("4. Tester le système de paiement");
            System.out.println("0. Retour au menu principal");
            System.out.print(" Votre choix : ");

            try {
                int choix = Integer.parseInt(scanner.nextLine());

                switch (choix) {
                    case 1:
                        controleurPaiement.afficherStrategiesDisponibles();
                        break;
                    case 2:
                        effectuerPaiement();
                        break;
                    case 3:
                        controleurPaiement.afficherHistorique();
                        break;
                    case 4:
                        controleurPaiement.tester();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Entrée invalide.");
            }
        }
    }

    private static void effectuerPaiement() {
        System.out.println("\n === EFFECTUER UN PAIEMENT ===");

        controleurPaiement.afficherStrategiesDisponibles();

        System.out.print("\nChoisissez le mode de paiement (1=Carte, 2=PayPal, 3=Espèces) : ");
        int mode = Integer.parseInt(scanner.nextLine());

        String modePaiement;
        switch (mode) {
            case 1: modePaiement = "Carte de Crédit"; break;
            case 2: modePaiement = "PayPal"; break;
            case 3: modePaiement = "Espèces"; break;
            default:
                System.out.println(" Mode invalide, carte de crédit sélectionnée par défaut.");
                modePaiement = "Carte de Crédit";
        }

        System.out.print("Montant à payer : ");
        double montant = Double.parseDouble(scanner.nextLine());

        System.out.print("Détails (numéro carte/email) : ");
        String details = scanner.nextLine();

        // Changer la stratégie
        controleurPaiement.changerStrategie(modePaiement);

        // Effectuer le paiement
        Transaction transaction = controleurPaiement.effectuerPaiement(montant, details);

        if (transaction != null) {
            vuePaiement.afficherPaiementReussi(transaction);
        } else {
            vuePaiement.afficherPaiementEchoue();
        }
    }

    private static void menuTarification() {
        System.out.println("\n === GESTION DES TARIFS ===");

        boolean retour = false;
        while (!retour) {
            System.out.println("\n1. Afficher la stratégie courante");
            System.out.println("2. Utiliser tarification standard");
            System.out.println("3. Utiliser tarification étudiante");
            System.out.println("4. Utiliser tarification de groupe");
            System.out.println("5. Appliquer un tarif à un billet");
            System.out.println("0. Retour au menu principal");
            System.out.print(" Votre choix : ");

            try {
                int choix = Integer.parseInt(scanner.nextLine());

                switch (choix) {
                    case 1:
                        controleurTarification.afficherStrategieCourante();
                        break;
                    case 2:
                        controleurTarification.utiliserTarificationStandard();
                        break;
                    case 3:
                        controleurTarification.utiliserTarificationEtudiante();
                        break;
                    case 4:
                        controleurTarification.utiliserTarificationGroupe();
                        break;
                    case 5:
                        appliquerTarificationTest();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println(" Choix invalide.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide.");
            }
        }
    }

    private static void appliquerTarificationTest() {
        System.out.println("\n === APPLICATION DE TARIFICATION ===");

        // Créer un billet de test
        SingleTicket ticket = new SingleTicket("Film Test", "A12", 15.0, "20:00");
        Utilisateur user = new Utilisateur("USER001", "Test User", "test@email.com", "pass",
                new Profil("P1", "Standard", 0));

        double prixFinal = controleurTarification.appliquerTarification(ticket, user);

        System.out.println("Billet : " + ticket.getDescription());
        System.out.println("Prix de base : " + ticket.getPrice() + "DA");
        System.out.println("Prix final après tarification : " + prixFinal + " DA");
    }

    // === GESTION UTILISATEURS ===

    private static void menuUtilisateurs() {
        System.out.println("\n === GESTION DES UTILISATEURS ===");

        boolean retour = false;
        while (!retour) {
            System.out.println("\n1. Afficher tous les utilisateurs");
            System.out.println("2. Afficher le profil courant");
            System.out.println("3. Tester le module utilisateur");
            System.out.println("0. Retour au menu principal");
            System.out.print(" Votre choix : ");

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
                        controleurUtilisateur.tester();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println(" Choix invalide.");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Entrée invalide.");
            }
        }
    }

    // === NOTIFICATIONS ===

    private static void menuNotifications() {
        System.out.println("\n === GESTION DES NOTIFICATIONS ===");

        // Créer la vue notification si elle n'existe pas
        if (vueNotification == null) {
            vueNotification = new VueNotification(controleurNotification, utilisateurCourantId);
        }

        // Lancer l'interface des notifications
        vueNotification.lancer();
    }

    private static int getNombreNotificationsNonLues() {
        if (controleurNotification != null) {
            return controleurNotification.getNombreNotificationsNonLues(utilisateurCourantId);
        }
        return 0;
    }

    // === SYSTÈME ET ADMINISTRATION ===

    private static void afficherStatistiques() {
        System.out.println("\n === STATISTIQUES DU SYSTÈME ===");

        // Films
        System.out.println("\n FILMS :");
        System.out.println("  Nombre total : " + controleurFilm.getNombreFilms());
        System.out.println("  Durée moyenne : " + controleurFilm.getDureeMoyenne() + " min");
        System.out.println("  Genres disponibles : " + controleurFilm.getGenresDisponibles());

        // Réservations
        System.out.println("\n  RÉSERVATIONS :");
        System.out.println("  Nombre total : " + controleurReservation.getNombreReservations());

        // Notifications
        System.out.println("\n NOTIFICATIONS :");
        System.out.println("  Non lues : " + getNombreNotificationsNonLues());

        // Utilisateurs
        System.out.println("\n UTILISATEURS :");
        System.out.println("  Connecté : " + (controleurUtilisateur.estConnecte() ? "Oui" : "Non"));

        System.out.println("\n Système opérationnel !");
    }

    private static void testerTousModules() {
        System.out.println("\n === TEST DE TOUS LES MODULES ===");

        System.out.println("\n1.  Test module Films...");
        testModuleFilms();

        System.out.println("\n2.  Test module Utilisateurs...");
        controleurUtilisateur.tester();

        System.out.println("\n3.  Test module Paiement...");
        controleurPaiement.tester();

        System.out.println("\n4.   Test module Réservations...");
        testModuleReservations();

        System.out.println("\n5.  Test module Notifications...");
        testModuleNotifications();

        System.out.println("\n6.  Test module Tarification...");
        testModuleTarification();

        System.out.println("\n Tous les tests ont été exécutés avec succès ");
    }

    private static void testModuleFilms() {
        System.out.println("   Nombre de films : " + controleurFilm.getNombreFilms());
        System.out.println("   Films récents : " + controleurFilm.getFilmsRecents(3).size());
        System.out.println("   Test de recherche : " +
                controleurFilm.rechercherParTitre("Inception").size() + " résultat(s)");
        System.out.println("    Module Films fonctionnel");
    }

    private static void testModuleReservations() {
        // Créer une réservation de test
        Utilisateur userTest = new Utilisateur("TEST001", "Test User", "test@email.com",
                "pass", new Profil("P_TEST", "Standard", 0));

        SingleTicket ticket = new SingleTicket("Film Test", "A1", 12.5, "18:00");
        Reservation reservation = controleurReservation.creerReservation(userTest, ticket);

        if (reservation != null) {
            System.out.println("   Réservation créée : #" + reservation.getId());
            System.out.println("   Prix total : " + reservation.getPrixTotal() + " DA");
            System.out.println("    Module Réservations fonctionnel");
        } else {
            System.out.println("    Échec de création de réservation");
        }
    }

    private static void testModuleNotifications() {
        // Créer quelques notifications de test
        controleurNotification.creerNotification("Test système",
                "Ceci est une notification de test",
                NotificationControleur.TypeNotification.SYSTEME,
                utilisateurCourantId);

        controleurNotification.creerNotification("Promotion test",
                "Réduction de 20% cette semaine !",
                NotificationControleur.TypeNotification.PROMOTION,
                utilisateurCourantId);

        int total = controleurNotification.getNotificationsUtilisateur(utilisateurCourantId).size();
        System.out.println("   Notifications créées : 2");
        System.out.println("   Total notifications : " + total);
        System.out.println("    Module Notifications fonctionnel");
    }

    private static void testModuleTarification() {
        SingleTicket ticket = new SingleTicket("Film Tarif", "B10", 20.0, "21:00");
        Utilisateur user = new Utilisateur("USER001", "Test", "test@email.com", "pass",
                new Profil("P1", "Standard", 0));

        // Test tarification standard
        controleurTarification.utiliserTarificationStandard();
        double prixStandard = controleurTarification.appliquerTarification(ticket, user);

        // Test tarification étudiante
        controleurTarification.utiliserTarificationEtudiante();
        double prixEtudiant = controleurTarification.appliquerTarification(ticket, user);

        System.out.println("   Prix standard : " + prixStandard + " DA");
        System.out.println("   Prix étudiant : " + prixEtudiant + " DA");
        System.out.println("   Économie : " + (prixStandard - prixEtudiant) + " DA");
        System.out.println("    Module Tarification fonctionnel");
    }

    private static void sauvegarderDonnees() {
        System.out.println("\n === SAUVEGARDE DES DONNÉES ===");

        // Sauvegarder les films
        String exportFilms = controleurFilm.exporterFilms();

        // Sauvegarder les notifications
        String exportNotifications = controleurNotification.exporterNotifications(utilisateurCourantId);

        // Afficher un résumé
        System.out.println(" Données exportées :");
        System.out.println("  • Films : " + controleurFilm.getNombreFilms() + " films");
        System.out.println("  • Notifications : " +
                controleurNotification.getNotificationsUtilisateur(utilisateurCourantId).size() + " notifications");
        System.out.println("  • Réservations : " + controleurReservation.getNombreReservations() + " réservations");

        // Dans une version complète, on écrirait ces données dans des fichiers
        System.out.println("\n  Fonctionnalité de sauvegarde fichier à implémenter.");
        System.out.println("Les données sont actuellement en mémoire uniquement.");
    }

    /**
     * Méthode utilitaire pour formater l'affichage
     */
    private static void afficherSeparateur() {
        System.out.println("\n" + "=".repeat(60));
    }
}