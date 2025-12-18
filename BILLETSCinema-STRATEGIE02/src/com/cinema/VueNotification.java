package com.cinema;

import com.cinema.Notification;
import com.cinema.NotificationControleur;
import java.util.List;
import java.util.Scanner;

/**
 * Vue pour l'interface utilisateur des notifications
 * Gère l'affichage et l'interaction avec les notifications
 */
public class VueNotification {

    private NotificationControleur controleurNotification;
    private Scanner scanner;
    private String utilisateurCourantId;

    // Couleurs ANSI pour le terminal
    private static final String RESET = "\u001B[0m";
    private static final String ROUGE = "\u001B[31m";
    private static final String VERT = "\u001B[32m";
    private static final String JAUNE = "\u001B[33m";
    private static final String BLEU = "\u001B[34m";
    private static final String MAGENTA = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String GRAS = "\u001B[1m";

    // === CONSTRUCTEUR ===
    public VueNotification(NotificationControleur controleur, String utilisateurId) {
        this.controleurNotification = controleur;
        this.scanner = new Scanner(System.in);
        this.utilisateurCourantId = utilisateurId;
    }

    // === MÉTHODES D'AFFICHAGE ===

    /**
     * Afficher une notification de manière détaillée
     */
    public void afficherNotificationDetail(Notification notification) {
        if (notification == null) {
            afficherMessageErreur("Notification non trouvée");
            return;
        }

        String couleurType = getCouleurPourType(notification.getType());
        String statut = notification.isLue() ? "✅ LU" : "🔴 NON LU";

        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    NOTIFICATION                           ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.printf("║ ID: %-55s ║\n", notification.getId());
        System.out.printf("║ Statut: %-50s ║\n", statut);
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %s%-58s%s ║\n",
                couleurType + GRAS,
                centerText(notification.getTitre(), 58),
                RESET);
        System.out.println("╠══════════════════════════════════════════════════════════════╣");

        // Afficher le message avec formatage
        afficherTexteFormate(notification.getMessage(), 58);

        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.printf("║ 📅 Créée: %-48s ║\n",
                formaterDate(notification.getDateCreation()));

        if (notification.isLue() && notification.getDateLecture() != null) {
            System.out.printf("║ 📖 Lue: %-50s ║\n",
                    formaterDate(notification.getDateLecture()));
        }

        System.out.printf("║ 🏷  Type: %s%-48s%s ║\n",
                couleurType, notification.getType(), RESET);
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
    }

    /**
     * Afficher une notification en mode liste
     */
    public void afficherNotificationListe(Notification notification) {
        if (notification == null) return;

        String icone = notification.isLue() ? "✓" : "●";
        String couleur = notification.isLue() ? VERT : ROUGE;
        String typeIcone = getIconePourType(notification.getType());
        String dateFormatee = formaterDateCourte(notification.getDateCreation());

        System.out.printf("%s%-2s%s │ %-10s │ %s%-35s%s │ %-25s │\n",
                couleur, icone, RESET,
                dateFormatee,
                GRAS, limiterTexte(notification.getTitre(), 35), RESET,
                typeIcone + " " + notification.getType());
    }

    /**
     * Afficher la liste des notifications
     */
    public void afficherListeNotifications(List<Notification> notifications) {
        if (notifications == null || notifications.isEmpty()) {
            afficherMessageInfo("Aucune notification disponible");
            return;
        }

        // Compter les notifications non lues
        long nonLues = notifications.stream().filter(n -> !n.isLue()).count();

        System.out.println("\n┌────┬────────────┬─────────────────────────────────────┬───────────────────────────┐");
        System.out.println("│    │    DATE    │               TITRE                 │          TYPE            │");
        System.out.println("├────┼────────────┼─────────────────────────────────────┼───────────────────────────┤");

        for (Notification notification : notifications) {
            afficherNotificationListe(notification);
        }

        System.out.println("└────┴────────────┴─────────────────────────────────────┴───────────────────────────┘");
        System.out.printf("%s%d notification(s) - %d non lue(s)%s\n",
                GRAS, notifications.size(), nonLues, RESET);
    }

    /**
     * Afficher les notifications sous forme de cartes
     */
    public void afficherNotificationsCartes(List<Notification> notifications) {
        if (notifications == null || notifications.isEmpty()) {
            System.out.println("\n╔════════════════════════════════════════════╗");
            System.out.println("║      AUCUNE NOTIFICATION                 ║");
            System.out.println("╚════════════════════════════════════════════╝");
            return;
        }

        int largeur = 50;

        for (int i = 0; i < notifications.size(); i++) {
            Notification notification = notifications.get(i);
            String couleurType = getCouleurPourType(notification.getType());
            String typeIcone = getIconePourType(notification.getType());
            String statutIcone = notification.isLue() ? "✅" : "🔴";

            System.out.println("\n┌──────────────────────────────────────────────────┐");
            System.out.printf("│ %s%-46s%s │\n",
                    GRAS + couleurType,
                    centerText(typeIcone + " " + notification.getTitre(), 46),
                    RESET);
            System.out.println("├──────────────────────────────────────────────────┤");

            // Message
            afficherTexteCarte(notification.getMessage(), 48);

            System.out.println("├──────────────────────────────────────────────────┤");
            System.out.printf("│ %-46s │\n",
                    "📅 " + formaterDateCourte(notification.getDateCreation()));
            System.out.printf("│ %-46s │\n",
                    statutIcone + " " + (notification.isLue() ? "Lue" : "Non lue"));
            System.out.println("└──────────────────────────────────────────────────┘");

            if (i < notifications.size() - 1) {
                System.out.println();
            }
        }
    }

    /**
     * Afficher le badge de notifications (pour en-tête)
     */
    public void afficherBadgeNotifications() {
        int nonLues = controleurNotification.getNombreNotificationsNonLues(utilisateurCourantId);

        if (nonLues > 0) {
            System.out.printf("\n%s🔔 %d notification(s) non lue(s)%s\n",
                    ROUGE + GRAS, nonLues, RESET);
        } else {
            System.out.printf("\n%s📭 Aucune notification non lue%s\n",
                    VERT, RESET);
        }
    }

    /**
     * Afficher le menu principal des notifications
     */
    public void afficherMenuNotifications() {
        int nonLues = controleurNotification.getNombreNotificationsNonLues(utilisateurCourantId);
        String badgeNonLues = nonLues > 0 ? " (" + ROUGE + nonLues + RESET + ")" : "";

        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║           GESTION DES NOTIFICATIONS             ║");
        System.out.printf("║              %s🔔 NOTIFICATIONS%s%21s ║\n",
                BLEU + GRAS, RESET, badgeNonLues);
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.println("║ 1. 📋 Toutes les notifications                  ║");
        System.out.println("║ 2. 🔴 Notifications non lues                    ║");
        System.out.println("║ 3. 🔍 Voir une notification par ID              ║");
        System.out.println("║ 4. ✅ Marquer comme lue                         ║");
        System.out.println("║ 5. ✅ Marquer TOUTES comme lues                 ║");
        System.out.println("║ 6. 🗑  Supprimer une notification                ║");
        System.out.println("║ 7. 📊 Statistiques                              ║");
        System.out.println("║ 8. 🎬 Notifications système                     ║");
        System.out.println("║ 9. 📤 Exporter les notifications                ║");
        System.out.println("║ 0. ↩️  Retour au menu principal                  ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.print("Votre choix : ");
    }

    /**
     * Afficher les statistiques des notifications
     */
    public void afficherStatistiquesNotifications() {
        List<Notification> toutes = controleurNotification.getNotificationsUtilisateur(utilisateurCourantId);
        List<Notification> nonLues = controleurNotification.getNotificationsNonLues(utilisateurCourantId);

        long total = toutes.size();
        long lues = total - nonLues.size();

        // Compter par type
        long systeme = toutes.stream().filter(n -> n.getType().contains("SYSTEME")).count();
        long alertes = toutes.stream().filter(n -> n.getType().contains("ALERTE")).count();
        long infos = toutes.stream().filter(n -> n.getType().contains("INFO")).count();
        long promotions = toutes.stream().filter(n -> n.getType().contains("PROMOTION")).count();

        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║        STATISTIQUES DES NOTIFICATIONS           ║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.printf("║ 📊 Total: %-38d ║\n", total);
        System.out.printf("║ ✅ Lues: %-39d ║\n", lues);
        System.out.printf("║ 🔴 Non lues: %-35d ║\n", nonLues.size());

        if (total > 0) {
            int pourcentageLues = (int)((lues * 100) / total);
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.println("║              RÉPARTITION PAR TYPE               ║");
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.printf("║ 🔧 Système: %-36d ║\n", systeme);
            System.out.printf("║ ⚠️  Alertes: %-36d ║\n", alertes);
            System.out.printf("║ ℹ️  Informations: %-31d ║\n", infos);
            System.out.printf("║ 🏷  Promotions: %-32d ║\n", promotions);

            // Afficher une barre de progression
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.println("║              PROGRESSION                        ║");
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.print("║ ");
            afficherBarreProgression(pourcentageLues, 40);
            System.out.printf(" %3d%% ║\n", pourcentageLues);
        }

        System.out.println("╚══════════════════════════════════════════════════╝");
    }

    // === MÉTHODES D'INTERACTION ===

    /**
     * Afficher les notifications non lues
     */
    public void afficherNotificationsNonLues() {
        List<Notification> nonLues = controleurNotification.getNotificationsNonLues(utilisateurCourantId);

        if (nonLues.isEmpty()) {
            afficherMessageSucces("✅ Toutes vos notifications sont lues !");
        } else {
            System.out.println("\n" + CYAN + GRAS + "🔴 NOTIFICATIONS NON LUES :" + RESET);
            afficherNotificationsCartes(nonLues);

            System.out.print("\nVoulez-vous marquer toutes comme lues ? (O/N) : ");
            String reponse = scanner.nextLine().toUpperCase();

            if (reponse.equals("O") || reponse.equals("OUI")) {
                controleurNotification.marquerToutesCommeLues(utilisateurCourantId);
                afficherMessageSucces("✅ Toutes les notifications ont été marquées comme lues !");
            }
        }
    }

    /**
     * Consulter une notification par ID
     */
    public void consulterNotificationParId() {
        System.out.print("\nID de la notification : ");
        String id = scanner.nextLine();

        List<Notification> toutes = controleurNotification.getNotificationsUtilisateur(utilisateurCourantId);
        Notification notification = toutes.stream()
                .filter(n -> n.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (notification != null) {
            afficherNotificationDetail(notification);

            if (!notification.isLue()) {
                System.out.print("\nMarquer comme lue ? (O/N) : ");
                String reponse = scanner.nextLine().toUpperCase();

                if (reponse.equals("O") || reponse.equals("OUI")) {
                    controleurNotification.marquerCommeLue(id, utilisateurCourantId);
                    afficherMessageSucces("✅ Notification marquée comme lue !");
                }
            }
        } else {
            afficherMessageErreur("❌ Notification non trouvée ou non accessible");
        }
    }

    /**
     * Marquer une notification comme lue
     */
    public void marquerNotificationLue() {
        System.out.print("\nID de la notification à marquer comme lue : ");
        String id = scanner.nextLine();

        boolean succes = controleurNotification.marquerCommeLue(id, utilisateurCourantId);

        if (succes) {
            afficherMessageSucces("✅ Notification marquée comme lue !");
        } else {
            afficherMessageErreur("❌ Notification non trouvée ou déjà lue");
        }
    }

    /**
     * Supprimer une notification
     */
    public void supprimerNotification() {
        System.out.print("\nID de la notification à supprimer : ");
        String id = scanner.nextLine();

        // Vérifier que la notification existe et appartient à l'utilisateur
        List<Notification> toutes = controleurNotification.getNotificationsUtilisateur(utilisateurCourantId);
        Notification notification = toutes.stream()
                .filter(n -> n.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (notification != null) {
            afficherNotificationDetail(notification);

            System.out.print("\n" + ROUGE + "⚠️  Confirmer la suppression ? (O/N) : " + RESET);
            String confirmation = scanner.nextLine().toUpperCase();

            if (confirmation.equals("O") || confirmation.equals("OUI")) {
                boolean succes = controleurNotification.supprimerNotification(id, utilisateurCourantId);

                if (succes) {
                    afficherMessageSucces("✅ Notification supprimée avec succès !");
                } else {
                    afficherMessageErreur("❌ Erreur lors de la suppression");
                }
            } else {
                afficherMessageInfo("❌ Suppression annulée");
            }
        } else {
            afficherMessageErreur("❌ Notification non trouvée ou non accessible");
        }
    }

    /**
     * Afficher les notifications système
     */
    public void afficherNotificationsSysteme() {
        List<Notification> toutes = controleurNotification.getNotificationsUtilisateur(utilisateurCourantId);
        List<Notification> systeme = toutes.stream()
                .filter(n -> n.getType().contains("SYSTEME"))
                .toList();

        if (systeme.isEmpty()) {
            afficherMessageInfo("Aucune notification système");
        } else {
            System.out.println("\n" + JAUNE + GRAS + "🔧 NOTIFICATIONS SYSTÈME :" + RESET);
            afficherListeNotifications(systeme);
        }
    }

    /**
     * Exporter les notifications
     */
    public void exporterNotifications() {
        String export = controleurNotification.exporterNotifications(utilisateurCourantId);

        System.out.println("\n" + CYAN + GRAS + "📤 EXPORT DES NOTIFICATIONS :" + RESET);
        System.out.println(export);

        System.out.print("\nVoulez-vous sauvegarder dans un fichier ? (O/N) : ");
        String reponse = scanner.nextLine().toUpperCase();

        if (reponse.equals("O") || reponse.equals("OUI")) {
            // Ici, vous pourriez ajouter la logique de sauvegarde dans un fichier
            System.out.println("Fonctionnalité de sauvegarde fichier à implémenter...");
        }
    }

    /**
     * Lancer l'interface des notifications
     */
    public void lancer() {
        boolean retour = false;

        // Afficher le badge de notifications
        afficherBadgeNotifications();

        while (!retour) {
            afficherMenuNotifications();
            int choix = lireChoix();

            switch (choix) {
                case 1: // Toutes les notifications
                    List<Notification> toutes = controleurNotification.getNotificationsUtilisateur(utilisateurCourantId);
                    afficherNotificationsCartes(toutes);
                    break;

                case 2: // Non lues
                    afficherNotificationsNonLues();
                    break;

                case 3: // Par ID
                    consulterNotificationParId();
                    break;

                case 4: // Marquer comme lue
                    marquerNotificationLue();
                    break;

                case 5: // Marquer toutes comme lues
                    controleurNotification.marquerToutesCommeLues(utilisateurCourantId);
                    afficherMessageSucces("✅ Toutes les notifications ont été marquées comme lues !");
                    break;

                case 6: // Supprimer
                    supprimerNotification();
                    break;

                case 7: // Statistiques
                    afficherStatistiquesNotifications();
                    break;

                case 8: // Notifications système
                    afficherNotificationsSysteme();
                    break;

                case 9: // Exporter
                    exporterNotifications();
                    break;

                case 0: // Retour
                    retour = true;
                    break;

                default:
                    afficherMessageErreur("❌ Choix invalide !");
            }

            if (!retour) {
                System.out.print("\nAppuyez sur Entrée pour continuer...");
                scanner.nextLine();

                // Rafraîchir le badge
                afficherBadgeNotifications();
            }
        }
    }

    // === MÉTHODES UTILITAIRES PRIVÉES ===

    /**
     * Lire un choix numérique
     */
    private int lireChoix() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Afficher un texte formaté dans une carte
     */
    private void afficherTexteCarte(String texte, int largeurMax) {
        if (texte == null || texte.isEmpty()) {
            System.out.printf("│ %-" + largeurMax + "s │\n", "Aucun message");
            return;
        }

        String[] mots = texte.split(" ");
        StringBuilder ligne = new StringBuilder();

        for (String mot : mots) {
            if (ligne.length() + mot.length() + 1 > largeurMax) {
                System.out.printf("│ %-" + largeurMax + "s │\n", ligne.toString());
                ligne = new StringBuilder(mot);
            } else {
                if (ligne.length() > 0) {
                    ligne.append(" ");
                }
                ligne.append(mot);
            }
        }

        if (ligne.length() > 0) {
            System.out.printf("│ %-" + largeurMax + "s │\n", ligne.toString());
        }
    }

    /**
     * Afficher un texte formaté
     */
    private void afficherTexteFormate(String texte, int largeurMax) {
        if (texte == null || texte.isEmpty()) {
            System.out.printf("║ %-" + largeurMax + "s ║\n", "Aucun message");
            return;
        }

        String[] mots = texte.split(" ");
        StringBuilder ligne = new StringBuilder();

        for (String mot : mots) {
            if (ligne.length() + mot.length() + 1 > largeurMax) {
                System.out.printf("║ %-" + largeurMax + "s ║\n", ligne.toString());
                ligne = new StringBuilder(mot);
            } else {
                if (ligne.length() > 0) {
                    ligne.append(" ");
                }
                ligne.append(mot);
            }
        }

        if (ligne.length() > 0) {
            System.out.printf("║ %-" + largeurMax + "s ║\n", ligne.toString());
        }
    }

    /**
     * Formater une date de manière lisible
     */
    private String formaterDate(java.util.Date date) {
        if (date == null) return "N/A";
        return new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(date);
    }

    /**
     * Formater une date de manière courte
     */
    private String formaterDateCourte(java.util.Date date) {
        if (date == null) return "N/A";
        return new java.text.SimpleDateFormat("dd/MM HH:mm").format(date);
    }

    /**
     * Limiter la longueur d'un texte
     */
    private String limiterTexte(String texte, int longueurMax) {
        if (texte == null) return "";
        if (texte.length() <= longueurMax) return texte;
        return texte.substring(0, longueurMax - 3) + "...";
    }

    /**
     * Centrer un texte
     */
    private String centerText(String text, int width) {
        if (text.length() >= width) {
            return text.substring(0, width);
        }

        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text + " ".repeat(width - text.length() - padding);
    }

    /**
     * Obtenir une couleur pour un type de notification
     */
    private String getCouleurPourType(String type) {
        if (type == null) return CYAN;

        type = type.toUpperCase();

        if (type.contains("ALERTE") || type.contains("URGENCE")) return ROUGE;
        if (type.contains("SYSTEME")) return JAUNE;
        if (type.contains("PROMOTION")) return MAGENTA;
        if (type.contains("INFO")) return BLEU;
        return CYAN;
    }

    /**
     * Obtenir une icône pour un type de notification
     */
    private String getIconePourType(String type) {
        if (type == null) return "ℹ️";

        type = type.toUpperCase();

        if (type.contains("ALERTE") || type.contains("URGENCE")) return "⚠️";
        if (type.contains("SYSTEME")) return "🔧";
        if (type.contains("PROMOTION")) return "🏷️";
        if (type.contains("FILM")) return "🎬";
        if (type.contains("SEANCE")) return "🎥";
        return "ℹ️";
    }

    /**
     * Afficher un message de succès
     */
    private void afficherMessageSucces(String message) {
        System.out.println("\n" + VERT + "✓ " + message + RESET);
    }

    /**
     * Afficher un message d'erreur
     */
    private void afficherMessageErreur(String message) {
        System.out.println("\n" + ROUGE + "✗ " + message + RESET);
    }

    /**
     * Afficher un message d'information
     */
    private void afficherMessageInfo(String message) {
        System.out.println("\n" + BLEU + "ℹ " + message + RESET);
    }

    /**
     * Afficher une barre de progression
     */
    private void afficherBarreProgression(int pourcentage, int largeur) {
        int barres = (pourcentage * largeur) / 100;

        System.out.print(VERT);
        for (int i = 0; i < barres; i++) {
            System.out.print("█");
        }

        System.out.print(ROUGE);
        for (int i = barres; i < largeur; i++) {
            System.out.print("░");
        }
        System.out.print(RESET);
    }

    // === POINT D'ENTRÉE POUR TEST ===

    public static void main(String[] args) {
        // Créer un contrôleur de notification (à adapter selon votre implémentation)
        // NotificationControleur controleur = new NotificationControleur();
        // VueNotification vue = new VueNotification(controleur, "USER001");
        // vue.lancer();

        System.out.println("⚠️  Note: Cette vue nécessite un NotificationControleur fonctionnel.");
        System.out.println("Pour tester, créez d'abord le contrôleur de notification.");
    }
}