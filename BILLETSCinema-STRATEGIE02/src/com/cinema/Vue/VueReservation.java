package com.cinema.Vue;

import com.cinema.Modele.Reservation;
import com.cinema.Modele.Utilisateur;
import com.cinema.Composition.SingleTicket;
import com.cinema.Composition.TicketComponent;
import com.cinema.Composition.TicketPackage;
import com.cinema.Controleur.ControleurReservation;

import java.util.List;
import java.util.Scanner;

/**
 * VueReservation - Interface utilisateur pour la gestion des réservations
 * Membre 5 - Couche Vue (MVC)
 *
 * Affiche les réservations et interagit avec l'utilisateur
 */
public class VueReservation {

    // === ATTRIBUTS ===
    private ControleurReservation controleur;
    private Scanner scanner;
    private boolean modeCouleur;
    private String langue; // "FR", "EN", "AR"

    // === CODES COULEURS ANSI ===
    private static final String RESET = "\u001B[0m";
    private static final String ROUGE = "\u001B[31m";
    private static final String VERT = "\u001B[32m";
    private static final String JAUNE = "\u001B[33m";
    private static final String BLEU = "\u001B[34m";
    private static final String MAGENTA = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String GRAS = "\u001B[1m";

    // === CONSTRUCTEURS ===

    /**
     * Constructeur par défaut
     */
    public VueReservation() {
        this.controleur = new ControleurReservation();
        this.scanner = new Scanner(System.in);
        this.modeCouleur = true;
        this.langue = "FR";
    }

    /**
     * Constructeur avec contrôleur spécifique
     */
    public VueReservation(ControleurReservation controleur) {
        this.controleur = controleur;
        this.scanner = new Scanner(System.in);
        this.modeCouleur = true;
        this.langue = "FR";
    }

    /**
     * Constructeur avec tous les paramètres
     */
    public VueReservation(ControleurReservation controleur, Scanner scanner,
                          boolean modeCouleur, String langue) {
        this.controleur = controleur;
        this.scanner = scanner;
        this.modeCouleur = modeCouleur;
        this.langue = langue;
    }

    // === MÉTHODES D'AFFICHAGE (PUBLIQUES) ===

    /**
     * Affiche le menu principal des réservations
     */
    public void afficherMenuPrincipal() {
        effacerConsole();
        afficherEnTete("SYSTÈME DE RÉSERVATION CINÉMA");

        System.out.println(couleur(CYAN, "╔══════════════════════════════════════╗"));
        System.out.println(couleur(CYAN, "║            MENU PRINCIPAL           ║"));
        System.out.println(couleur(CYAN, "╠══════════════════════════════════════╣"));
        System.out.println(couleur(CYAN, "║ 1. ") + "Nouvelle réservation billet simple");
        System.out.println(couleur(CYAN, "║ 2. ") + "Nouvelle réservation forfait");
        System.out.println(couleur(CYAN, "║ 3. ") + "Voir mes réservations");
        System.out.println(couleur(CYAN, "║ 4. ") + "Annuler une réservation");
        System.out.println(couleur(CYAN, "║ 5. ") + "Détails d'une réservation");
        System.out.println(couleur(CYAN, "║ 6. ") + "Afficher toutes les réservations");
        System.out.println(couleur(CYAN, "║ 7. ") + "Gérer les forfaits");
        System.out.println(couleur(CYAN, "║ 8. ") + "Statistiques");
        System.out.println(couleur(CYAN, "║ 9. ") + "Paramètres d'affichage");
        System.out.println(couleur(CYAN, "║ 0. ") + "Quitter");
        System.out.println(couleur(CYAN, "╚══════════════════════════════════════╝"));

        System.out.print(couleur(JAUNE, "\n Votre choix : "));
    }

    /**
     * Affiche l'écran de création d'un billet simple
     */
    public void afficherCreationBilletSimple(Utilisateur utilisateur) {
        effacerConsole();
        afficherEnTete(" NOUVELLE RÉSERVATION - BILLET SIMPLE");

        System.out.println(couleur(VERT, "\nInformations client :"));
        System.out.println("  Nom : " + couleur(GRAS, utilisateur.getNom()));
        System.out.println("  Email : " + utilisateur.getEmail());

        System.out.println(couleur(CYAN, "\nRemplissez les informations du billet :"));

        // Film
        System.out.print("  Nom du film : ");
        String film = scanner.nextLine();

        // Place
        System.out.print("  Numéro de place (ex: A12) : ");
        String place = scanner.nextLine();

        // Prix
        double prix = 0;
        while (prix <= 0) {
            System.out.print("  Prix (€) : ");
            try {
                prix = Double.parseDouble(scanner.nextLine());
                if (prix <= 0) {
                    System.out.println(couleur(ROUGE, "   Le prix doit être positif"));
                }
            } catch (NumberFormatException e) {
                System.out.println(couleur(ROUGE, "   Veuillez entrer un nombre valide"));
            }
        }

        // Heure
        System.out.print("  Heure de la séance (ex: 20:00) : ");
        String heure = scanner.nextLine();

        // Confirmation
        System.out.println(couleur(JAUNE, "\n RÉCAPITULATIF :"));
        System.out.println("  Film : " + film);
        System.out.println("  Place : " + place);
        System.out.println("  Prix : " + prix + "€");
        System.out.println("  Heure : " + heure);

        System.out.print(couleur(VERT, "\n Confirmer la réservation ? (O/N) : "));
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("O")) {
            Reservation reservation = controleur.creerReservationSimple(
                    utilisateur, film, place, prix, heure
            );

            afficherMessageSucces("Réservation créée avec succès !");
            afficherReservationDetaillee(reservation);

            System.out.println(couleur(JAUNE, "\n CODE DE RÉSERVATION : ") +
                    couleur(GRAS, reservation.getId()));
            System.out.println(couleur(CYAN, " Un email de confirmation a été envoyé."));
        } else {
            afficherMessageAnnulation("Réservation annulée.");
        }
    }

    /**
     * Affiche l'écran de création d'un forfait
     */
    public void afficherCreationForfait(Utilisateur utilisateur) {
        effacerConsole();
        afficherEnTete(" NOUVELLE RÉSERVATION - FORFAIT");

        System.out.println(couleur(CYAN, "\nCréez votre forfait :"));

        // Nom du forfait
        System.out.print("  Nom du forfait (ex: Famille, Duo) : ");
        String nomForfait = scanner.nextLine();

        // Réduction
        double reduction = 0;
        while (reduction <= 0 || reduction >= 1) {
            System.out.print("  Réduction en % (ex: 15 pour 15%) : ");
            try {
                reduction = Double.parseDouble(scanner.nextLine()) / 100;
                if (reduction <= 0 || reduction >= 1) {
                    System.out.println(couleur(ROUGE, "   La réduction doit être entre 1% et 99%"));
                }
            } catch (NumberFormatException e) {
                System.out.println(couleur(ROUGE, "   Veuillez entrer un nombre valide"));
            }
        }

        // Créer le forfait
        Reservation reservation = controleur.creerReservationForfait(
                utilisateur, nomForfait, reduction
        );

        afficherMessageSucces("Forfait créé ! Ajoutez maintenant des billets.");

        // Ajouter des billets au forfait
        boolean continuer = true;
        while (continuer) {
            System.out.println(couleur(CYAN, "\n AJOUTER UN BILLET AU FORFAIT"));

            System.out.print("  Nom du film : ");
            String film = scanner.nextLine();

            System.out.print("  Place : ");
            String place = scanner.nextLine();

            System.out.print("  Prix : ");
            double prix = Double.parseDouble(scanner.nextLine());

            System.out.print("  Heure : ");
            String heure = scanner.nextLine();

            // Ajouter le billet
            controleur.ajouterTicketAuForfait(
                    reservation.getId(),
                    new SingleTicket(film, place, prix, heure)
            );

            System.out.print(couleur(JAUNE, "\nAjouter un autre billet ? (O/N) : "));
            continuer = scanner.nextLine().equalsIgnoreCase("O");
        }

        afficherReservationDetaillee(reservation);
    }

    /**
     * Affiche la liste des réservations d'un utilisateur
     */
    public void afficherListeReservations(Utilisateur utilisateur) {
        effacerConsole();
        afficherEnTete(" MES RÉSERVATIONS");

        List<Reservation> reservations = controleur.getReservationsUtilisateur(utilisateur);

        if (reservations.isEmpty()) {
            afficherMessageInformation("Vous n'avez aucune réservation.");
            return;
        }

        System.out.println(couleur(VERT, " Total : " + reservations.size() + " réservation(s)\n"));

        // Tableau des réservations
        System.out.println(couleur(CYAN, "┌──────┬────────────┬──────────────────────┬──────────┬─────────┐"));
        System.out.println(couleur(CYAN, "│  #   │     ID     │        FILM         │   DATE   │  STATUT │"));
        System.out.println(couleur(CYAN, "├──────┼────────────┼──────────────────────┼──────────┼─────────┤"));

        int index = 1;
        for (Reservation res : reservations) {
            TicketComponent ticket = res.getTicketComponent();
            String nomFilm = (ticket instanceof SingleTicket) ?
                    ((SingleTicket) ticket).getNomEvenement() :
                    ((TicketPackage) ticket).getNomForfait();

            // Tronquer si trop long
            if (nomFilm.length() > 20) {
                nomFilm = nomFilm.substring(0, 17) + "...";
            }

            String statutCouleur;
            switch (res.getStatut()) {
                case "CONFIRME":
                    statutCouleur = couleur(VERT, " CONF");
                    break;
                case "ANNULEE":
                    statutCouleur = couleur(ROUGE, " ANNU");
                    break;
                default:
                    statutCouleur = couleur(JAUNE, " ATT");
            }

            System.out.printf("│ %-4d │ %-10s │ %-20s │ %-8s │ %-7s │\n",
                    index++,
                    res.getId().substring(0, Math.min(10, res.getId().length())),
                    nomFilm,
                    res.getDateReservation(),
                    statutCouleur);
        }

        System.out.println(couleur(CYAN, "└──────┴────────────┴──────────────────────┴──────────┴─────────┘"));

        // Options
        System.out.println(couleur(JAUNE, "\n Options :"));
        System.out.println("  [D] Voir détails d'une réservation");
        System.out.println("  [A] Annuler une réservation");
        System.out.println("  [R] Retour au menu");

        System.out.print(couleur(JAUNE, "\n Votre choix : "));
        String choix = scanner.nextLine();

        switch (choix.toUpperCase()) {
            case "D":
                System.out.print("Numéro de la réservation à voir : ");
                int num = Integer.parseInt(scanner.nextLine()) - 1;
                if (num >= 0 && num < reservations.size()) {
                    afficherReservationDetaillee(reservations.get(num));
                }
                break;
            case "A":
                System.out.print("Numéro de la réservation à annuler : ");
                int numAnnuler = Integer.parseInt(scanner.nextLine()) - 1;
                if (numAnnuler >= 0 && numAnnuler < reservations.size()) {
                    annulerReservation(reservations.get(numAnnuler));
                }
                break;
        }
    }

    /**
     * Affiche les détails d'une réservation
     */
    public void afficherReservationDetaillee(Reservation reservation) {
        effacerConsole();

        // En-tête coloré selon statut
        String couleurStatut = reservation.getStatut().equals("CONFIRME") ? VERT : ROUGE;
        afficherEnTete(couleur(couleurStatut, " DÉTAILS RÉSERVATION #" + reservation.getId()));

        // Informations générales
        System.out.println(couleur(CYAN, "\n INFORMATIONS GÉNÉRALES"));
        System.out.println(couleur(CYAN, "├────────────────────────────────────────┤"));
        System.out.printf("│ %-36s │\n", couleur(GRAS, "Client : ") + reservation.getUtilisateur().getNom());
        System.out.printf("│ %-36s │\n", couleur(GRAS, "Date réservation : ") + reservation.getDateReservation());
        System.out.printf("│ %-36s │\n", couleur(GRAS, "Statut : ") +
                getIconeStatut(reservation.getStatut()) + " " + reservation.getStatut());
        System.out.printf("│ %-36s │\n", couleur(GRAS, "Prix total : ") +
                couleur(VERT, reservation.getPrixTotal() + "€"));
        System.out.println(couleur(CYAN, "└────────────────────────────────────────┘"));

        // Détails du billet/forfait
        System.out.println(couleur(CYAN, "\n CONTENU DE LA RÉSERVATION"));
        System.out.println(couleur(CYAN, "┌────────────────────────────────────────┐"));

        TicketComponent ticket = reservation.getTicketComponent();
        if (ticket instanceof SingleTicket) {
            SingleTicket single = (SingleTicket) ticket;
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Type : ") + "Billet simple");
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Film : ") + single.getNomEvenement());
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Place : ") + single.getPlace());
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Heure : ") + single.getHeure());
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Prix : ") + single.getPrix() + "DA");
        } else if (ticket instanceof TicketPackage) {
            TicketPackage pack = (TicketPackage) ticket;
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Type : ") + "Forfait");
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Nom : ") + pack.getNomForfait());
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Réduction : ") +
                    (pack.getReduction() * 100) + "%");
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Nombre de billets : ") +
                    pack.getComposants().size());

            // Afficher les billets du forfait
            System.out.println(couleur(CYAN, "├────────────────────────────────────────┤"));
            System.out.printf("│ %-36s │\n", couleur(GRAS, "Billets inclus :"));

            int i = 1;
            for (TicketComponent comp : pack.getComposants()) {
                if (comp instanceof SingleTicket) {
                    SingleTicket t = (SingleTicket) comp;
                    System.out.printf("│   %d. %-33s │\n", i++,
                            t.getNomEvenement() + " - " + t.getPlace() +
                                    " (" + t.getPrix() + "DA)");
                }
            }
        }

        System.out.println(couleur(CYAN, "└────────────────────────────────────────┘"));


        System.out.println(couleur(JAUNE, "\n CODE D'ACCÈS"));
        System.out.println(couleur(CYAN, "┌────────────────────────────────────────┐"));
        System.out.printf("│ %-36s │\n", "ID: " + reservation.getId());
        System.out.println(couleur(CYAN, "└────────────────────────────────────────┘"));

        // Options
        System.out.println(couleur(JAUNE, "\n Options disponibles :"));
        if (reservation.getStatut().equals("CONFIRME")) {
            System.out.println("  [A] Annuler cette réservation");
            System.out.println("  [M] Modifier la réservation");
        }
        System.out.println("  [I] Imprimer le billet");
        System.out.println("  [E] Envoyer par email");
        System.out.println("  [R] Retour");

        System.out.print(couleur(JAUNE, "\n Votre choix : "));
        String choix = scanner.nextLine();

        switch (choix.toUpperCase()) {
            case "A":
                annulerReservation(reservation);
                break;
            case "I":
                afficherMessageSucces("Billet envoyé à l'imprimante.");
                break;
            case "E":
                afficherMessageSucces("Email envoyé à " + reservation.getUtilisateur().getEmail());
                break;
        }
    }

    /**
     * Affiche l'écran d'annulation de réservation
     */
    public void annulerReservation(Reservation reservation) {
        effacerConsole();
        afficherEnTete(" ANNULATION DE RÉSERVATION");

        System.out.println(couleur(ROUGE, "\n  ATTENTION : Cette action est irréversible !"));
        System.out.println("\nRéservation à annuler :");
        System.out.println("  ID : " + reservation.getId());
        System.out.println("  Film : " + getNomFilm(reservation));
        System.out.println("  Prix : " + reservation.getPrixTotal() + "DA");

        System.out.print(couleur(ROUGE, "\nÊtes-vous sûr de vouloir annuler ? (O/N) : "));
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("O")) {
            controleur.annulerReservation(reservation.getId());
            afficherMessageSucces("Réservation annulée avec succès.");

            // Afficher les détails de remboursement
            System.out.println(couleur(JAUNE, "\n INFORMATIONS DE REMBOURSEMENT :"));
            System.out.println("  Montant remboursé : " + reservation.getPrixTotal() + "DA");
            System.out.println("  Délai : 3-5 jours ouvrables");
            System.out.println("  Méthode : Carte utilisée lors de l'achat");
        } else {
            afficherMessageAnnulation("Annulation abandonnée.");
        }
    }

    /**
     * Affiche les statistiques des réservations
     */
    public void afficherStatistiques() {
        effacerConsole();
        afficherEnTete(" STATISTIQUES DES RÉSERVATIONS");

        // Statistiques simulées
        System.out.println(couleur(CYAN, "\n ACTIVITÉ GLOBALE"));
        System.out.println(couleur(CYAN, "├────────────────────────────────────────┤"));
        System.out.printf("│ %-36s │\n", "Réservations totales : " + couleur(GRAS, "147"));
        System.out.printf("│ %-36s │\n", "Réservations aujourd'hui : " + couleur(VERT, "12"));
        System.out.printf("│ %-36s │\n", "Taux d'annulation : " + couleur(ROUGE, "8%"));
        System.out.printf("│ %-36s │\n", "Chiffre d'affaires : " + couleur(VERT, "1,845€"));
        System.out.println(couleur(CYAN, "└────────────────────────────────────────┘"));

        // Graphique simple (simulé)
        System.out.println(couleur(JAUNE, "\n RÉPARTITION HEBDOMADAIRE"));
        System.out.println("  Lun:  15");
        System.out.println("  Mar:  18");
        System.out.println("  Mer: 22");
        System.out.println("  Jeu: 26");
        System.out.println("  Ven: 30");
        System.out.println("  Sam:  34");
        System.out.println("  Dim: 15");

        // Films les plus populaires
        System.out.println(couleur(MAGENTA, "\n FILMS LES PLUS POPULAIRES"));
        System.out.println("  1. Avengers: Endgame - 42 réservations");
        System.out.println("  2. Spider-Man: No Way Home - 38 réservations");
        System.out.println("  3. Dune: Part Two - 29 réservations");
        System.out.println("  4. Oppenheimer - 25 réservations");
        System.out.println("  5. Barbie - 22 réservations");
    }

    /**
     * Affiche les paramètres d'affichage
     */
    public void afficherParametres() {
        effacerConsole();
        afficherEnTete(" PARAMÈTRES D'AFFICHAGE");

        System.out.println(couleur(CYAN, "\nOptions disponibles :"));
        System.out.println("  1. " + (modeCouleur ? " " : " ") + "Mode couleur");
        System.out.println("  2. Langue : " + langue);
        System.out.println("  3. Format de date");
        System.out.println("  4. Devise : €");
        System.out.println("  5. Réinitialiser les paramètres");
        System.out.println("  0. Retour");

        System.out.print(couleur(JAUNE, "\n Votre choix : "));
        int choix = Integer.parseInt(scanner.nextLine());

        switch (choix) {
            case 1:
                modeCouleur = !modeCouleur;
                afficherMessageSucces("Mode couleur " + (modeCouleur ? "activé" : "désactivé"));
                break;
            case 2:
                System.out.print("Choisir langue (FR/EN/AR) : ");
                langue = scanner.nextLine();
                afficherMessageSucces("Langue changée : " + langue);
                break;
            case 5:
                modeCouleur = true;
                langue = "FR";
                afficherMessageSucces("Paramètres réinitialisés");
                break;
        }
    }

    // === MÉTHODES UTILITAIRES (PRIVÉES) ===

    /**
     * Efface la console (simulé)
     */
    private void effacerConsole() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    /**
     * Affiche un en-tête stylisé
     */
    private void afficherEnTete(String titre) {
        System.out.println(couleur(BLEU, "╔══════════════════════════════════════════════╗"));
        System.out.println(couleur(BLEU, "║ ") + centreTexte(titre, 42) + couleur(BLEU, " ║"));
        System.out.println(couleur(BLEU, "╚══════════════════════════════════════════════╝"));
    }

    /**
     * Centre un texte dans une largeur donnée
     */
    private String centreTexte(String texte, int largeur) {
        if (texte.length() >= largeur) {
            return texte.substring(0, largeur);
        }

        int espaceGauche = (largeur - texte.length()) / 2;
        int espaceDroite = largeur - texte.length() - espaceGauche;

        return " ".repeat(espaceGauche) + texte + " ".repeat(espaceDroite);
    }

    /**
     * Applique la couleur si activée
     */
    private String couleur(String codeCouleur, String texte) {
        return modeCouleur ? codeCouleur + texte + RESET : texte;
    }

    /**
     * Affiche un message de succès
     */
    public void afficherMessageSucces(String message) {
        System.out.println("\n" + couleur(VERT, " " + message));
        pause(2);
    }

    /**
     * Affiche un message d'erreur
     */
    public void afficherMessageErreur(String message) {
        System.out.println("\n" + couleur(ROUGE, " " + message));
        pause(2);
    }

    /**
     * Affiche un message d'information
     */
    public void afficherMessageInformation(String message) {
        System.out.println("\n" + couleur(JAUNE, "  " + message));
        pause(2);
    }

    /**
     * Affiche un message d'annulation
     */
    public void afficherMessageAnnulation(String message) {
        System.out.println("\n" + couleur(ROUGE, " " + message));
        pause(2);
    }

    /**
     * Pause l'exécution
     */
    private void pause(int secondes) {
        try {
            Thread.sleep(secondes * 1000);
        } catch (InterruptedException e) {
            // Ignorer
        }
    }

    /**
     * Récupère le nom du film d'une réservation
     */
    private String getNomFilm(Reservation reservation) {
        TicketComponent ticket = reservation.getTicketComponent();
        if (ticket instanceof SingleTicket) {
            return ((SingleTicket) ticket).getNomEvenement();
        } else if (ticket instanceof TicketPackage) {
            return "Forfait " + ((TicketPackage) ticket).getNomForfait();
        }
        return "Inconnu";
    }

    /**
     * Retourne l'icône correspondant au statut
     */
    private String getIconeStatut(String statut) {
        switch (statut) {
            case "CONFIRME": return "CONFIRME";
            case "ANNULEE": return "ANNULEE";
            case "EN_ATTENTE": return "EN_ATTENTE";
            case "REMBOURSEE": return "REMBOURSEE";
            default: return "ERREUR ";
        }
    }

    // === GETTERS & SETTERS ===

    public ControleurReservation getControleur() {
        return controleur;
    }

    public void setControleur(ControleurReservation controleur) {
        this.controleur = controleur;
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    public boolean isModeCouleur() {
        return modeCouleur;
    }

    public void setModeCouleur(boolean modeCouleur) {
        this.modeCouleur = modeCouleur;
    }

    public String getLangue() {
        return langue;
    }

    public void setLangue(String langue) {
        this.langue = langue;
    }

    // === MÉTHODE POUR FERMER LES RESSOURCES ===

    /**
     * Ferme le scanner et nettoie les ressources
     */
    public void fermer() {
        if (scanner != null) {
            scanner.close();
        }
    }
}