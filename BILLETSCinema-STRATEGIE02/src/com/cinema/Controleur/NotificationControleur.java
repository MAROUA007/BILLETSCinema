package com.cinema.Controleur;

import com.cinema.Modele.Notification;
import com.cinema.Modele.Utilisateur;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Contrôleur pour la gestion des notifications
 */
public class NotificationControleur {
    private List<Notification> notifications;
    private static NotificationControleur instance;

    public void afficherNotificationsNonLues(Utilisateur utilisateurConnecte) {
    }

    public void afficherStatistiques() {
    }

    // Types de notification
    public enum TypeNotification {
        INFO,
        ALERTE,
        PROMOTION,
        SYSTEME,
        FILM,
        SEANCE,
        URGENCE
    }

    // === CONSTRUCTEUR (Singleton) ===
    public NotificationControleur() {
        notifications = new ArrayList<>();
        initialiserNotificationsParDefaut();
    }

    public static NotificationControleur getInstance() {
        if (instance == null) {
            instance = new NotificationControleur();
        }
        return instance;
    }

    // === MÉTHODES CRUD ===

    /**
     * Créer une nouvelle notification
     */
    public Notification creerNotification(String titre, String message, TypeNotification type, String destinataireId) {
        String id = genererIdNotification();
        Notification notification = new Notification(
                id,
                titre,
                message,
                type.toString(),
                new Date(),
                false, // non lue par défaut
                destinataireId,
                null
        );

        notifications.add(notification);
        return notification;
    }

    /**
     * Créer une notification avec un type String (pour compatibilité)
     */
    public Notification creerNotification(String titre, String message, String type, String destinataireId) {
        TypeNotification typeEnum;
        try {
            typeEnum = TypeNotification.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            typeEnum = TypeNotification.INFO;
        }
        return creerNotification(titre, message, typeEnum, destinataireId);
    }

    /**
     * Marquer une notification comme lue (version avec utilisateur)
     */
    public boolean marquerCommeLue(String notificationId, String utilisateurId) {
        Optional<Notification> notificationOpt = getNotificationByIdAndUser(notificationId, utilisateurId);
        if (notificationOpt.isPresent()) {
            Notification notif = notificationOpt.get();
            notif.setLue(true);
            notif.setDateLecture(new Date());
            return true;
        }
        return false;
    }

    /**
     * Marquer une notification comme lue (version ancienne pour compatibilité)
     */
    public boolean marquerCommeLue(String notificationId) {
        Notification notif = getNotificationById(notificationId);
        if (notif != null) {
            notif.setLue(true);
            notif.setDateLecture(new Date());
            return true;
        }
        return false;
    }

    /**
     * Supprimer une notification avec vérification utilisateur
     */
    public boolean supprimerNotification(String notificationId, String utilisateurId) {
        Optional<Notification> notificationOpt = getNotificationByIdAndUser(notificationId, utilisateurId);
        if (notificationOpt.isPresent()) {
            notifications.remove(notificationOpt.get());
            return true;
        }
        return false;
    }

    /**
     * Supprimer une notification (version ancienne pour compatibilité)
     */
    public boolean supprimerNotification(String notificationId) {
        Notification notif = getNotificationById(notificationId);
        if (notif != null) {
            notifications.remove(notif);
            return true;
        }
        return false;
    }

    /**
     * Obtenir les notifications d'un utilisateur
     */
    public List<Notification> getNotificationsUtilisateur(String utilisateurId) {
        return notifications.stream()
                .filter(n -> n.getDestinataireId().equals(utilisateurId))
                .sorted((n1, n2) -> n2.getDateCreation().compareTo(n1.getDateCreation()))
                .collect(Collectors.toList());
    }

    /**
     * Méthode alias pour compatibilité
     */
    public List<Notification> getNotificationsParUtilisateur(String utilisateurId) {
        return getNotificationsUtilisateur(utilisateurId);
    }

    /**
     * Obtenir les notifications non lues d'un utilisateur
     */
    public List<Notification> getNotificationsNonLues(String utilisateurId) {
        return notifications.stream()
                .filter(n -> n.getDestinataireId().equals(utilisateurId) && !n.isLue())
                .sorted((n1, n2) -> n2.getDateCreation().compareTo(n1.getDateCreation()))
                .collect(Collectors.toList());
    }

    /**
     * Compter les notifications non lues
     */
    public int getNombreNotificationsNonLues(String utilisateurId) {
        return (int) notifications.stream()
                .filter(n -> n.getDestinataireId().equals(utilisateurId) && !n.isLue())
                .count();
    }

    /**
     * Marquer toutes les notifications comme lues
     */
    public void marquerToutesCommeLues(String utilisateurId) {
        notifications.stream()
                .filter(n -> n.getDestinataireId().equals(utilisateurId) && !n.isLue())
                .forEach(n -> {
                    n.setLue(true);
                    n.setDateLecture(new Date());
                });
    }

    /**
     * Obtenir une notification par ID avec vérification utilisateur
     */
    public Optional<Notification> getNotificationByIdAndUser(String id, String utilisateurId) {
        return notifications.stream()
                .filter(n -> n.getId().equals(id) && n.getDestinataireId().equals(utilisateurId))
                .findFirst();
    }

    // === NOTIFICATIONS SPÉCIFIQUES AU CINÉMA ===

    /**
     * Notifier l'ajout d'un nouveau film
     */
    public void notifierNouveauFilm(String filmTitre, String adminId) {
        creerNotification(
                "Nouveau Film Disponible",
                "Le film \"" + filmTitre + "\" a été ajouté à la programmation.",
                TypeNotification.FILM,
                adminId
        );
    }

    /**
     * Notifier plusieurs utilisateurs de l'ajout d'un film
     */
    public void notifierNouveauFilmPourTous(String filmTitre, String realisateur, String genre, List<String> utilisateursIds) {
        String message = String.format(
                "Nouveau film disponible : \"%s\"\nRéalisateur : %s\nGenre : %s",
                filmTitre, realisateur, genre
        );

        for (String userId : utilisateursIds) {
            creerNotification(
                    "Nouveau Film",
                    message,
                    TypeNotification.FILM,
                    userId
            );
        }
    }

    /**
     * Notifier une séance annulée
     */
    public void notifierSeanceAnnulee(String seanceId, String filmTitre, List<String> utilisateursIds) {
        for (String userId : utilisateursIds) {
            creerNotification(
                    "Séance Annulée",
                    "La séance du film \"" + filmTitre + "\" (ID: " + seanceId + ") a été annulée.",
                    TypeNotification.ALERTE,
                    userId
            );
        }
    }

    /**
     * Notifier une promotion spéciale
     */
    public void notifierPromotion(String titrePromo, String messagePromo, List<String> utilisateursIds) {
        for (String userId : utilisateursIds) {
            creerNotification(
                    titrePromo,
                    messagePromo,
                    TypeNotification.PROMOTION,
                    userId
            );
        }
    }

    /**
     * Notifier une promotion avec réduction
     */
    public void notifierPromotionAvecReduction(String titre, String description, double reduction, List<String> utilisateursIds) {
        String message = String.format(
                "%s\n Réduction de %.0f%% cette semaine seulement !",
                description, reduction
        );

        notifierPromotion(titre, message, utilisateursIds);
    }

    /**
     * Notifier un problème système aux administrateurs
     */
    public void notifierProblemeSysteme(String probleme, List<String> adminIds) {
        for (String adminId : adminIds) {
            creerNotification(
                    "Problème Système",
                    " " + probleme,
                    TypeNotification.SYSTEME,
                    adminId
            );
        }
    }

    /**
     * Notifier une maintenance système
     */
    public void notifierMaintenanceSysteme(Date dateDebut, int dureeHeures, List<String> utilisateursIds) {
        String message = String.format(
                "Le système sera en maintenance le %s pendant %d heures.",
                formaterDate(dateDebut),
                dureeHeures
        );

        for (String userId : utilisateursIds) {
            creerNotification(
                    "Maintenance Système",
                    message,
                    TypeNotification.SYSTEME,
                    userId
            );
        }
    }

    /**
     * Notifier un rappel de séance
     */
    public void notifierRappelSeance(String filmTitre, Date dateSeance, String heure, String salle, String utilisateurId) {
        String message = String.format(
                "Rappel : Séance de \"%s\"\n %s à %s\n Salle %s",
                filmTitre,
                formaterDate(dateSeance),
                heure,
                salle
        );

        creerNotification(
                "Rappel de Séance",
                message,
                TypeNotification.SEANCE,
                utilisateurId
        );
    }

    // === MÉTHODES UTILITAIRES ===

    private Notification getNotificationById(String id) {
        return notifications.stream()
                .filter(n -> n.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Générer un ID unique pour une notification
     */
    private String genererIdNotification() {
        return "NOTIF_" + System.currentTimeMillis() + "_" +
                (int)(Math.random() * 10000);
    }

    /**
     * Initialiser avec des notifications par défaut
     */
    private void initialiserNotificationsParDefaut() {
        // Notifications système
        creerNotification(
                "Bienvenue dans le système",
                "Bienvenue dans le système de gestion de cinéma CinéPlus",
                TypeNotification.SYSTEME,
                "ADMIN001"
        );

        creerNotification(
                "Mise à jour disponible",
                "Une nouvelle version du système est disponible avec de nouvelles fonctionnalités",
                TypeNotification.SYSTEME,
                "ADMIN001"
        );

        // Exemple de notification de film
        creerNotification(
                "Nouveautés de la semaine",
                "Découvrez les nouveaux films de la semaine :\n• Film Action\n• Comédie Romantique\n• Thriller",
                TypeNotification.FILM,
                "USER001"
        );
    }

    /**
     * Nettoyer les anciennes notifications (plus de 30 jours)
     */
    public void nettoyerAnciennesNotifications() {
        Date dateLimite = new Date(System.currentTimeMillis() - (30L * 24 * 60 * 60 * 1000)); // 30 jours
        notifications.removeIf(n -> n.getDateCreation().before(dateLimite));
    }

    /**
     * Exporter les notifications d'un utilisateur en texte
     */
    public String exporterNotifications(String utilisateurId) {
        List<Notification> userNotifications = getNotificationsUtilisateur(utilisateurId);

        if (userNotifications.isEmpty()) {
            return "Aucune notification à exporter.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== EXPORT DES NOTIFICATIONS ===\n");
        sb.append("Utilisateur: ").append(utilisateurId).append("\n");
        sb.append("Date d'export: ").append(formaterDate(new Date())).append("\n");
        sb.append("Total: ").append(userNotifications.size()).append(" notification(s)\n\n");

        for (int i = 0; i < userNotifications.size(); i++) {
            Notification notif = userNotifications.get(i);
            sb.append(String.format("=== NOTIFICATION %d/%d ===\n", i + 1, userNotifications.size()));
            sb.append("ID: ").append(notif.getId()).append("\n");
            sb.append("Titre: ").append(notif.getTitre()).append("\n");
            sb.append("Type: ").append(notif.getType()).append("\n");
            sb.append("Statut: ").append(notif.isLue() ? "Lue" : "Non lue").append("\n");
            sb.append("Date création: ").append(formaterDate(notif.getDateCreation())).append("\n");

            if (notif.isLue() && notif.getDateLecture() != null) {
                sb.append("Date lecture: ").append(formaterDate(notif.getDateLecture())).append("\n");
            }

            sb.append("Message:\n").append(notif.getMessage()).append("\n\n");
        }

        return sb.toString();
    }

    /**
     * Filtrer les notifications par type
     */
    public List<Notification> getNotificationsParType(String utilisateurId, TypeNotification type) {
        return notifications.stream()
                .filter(n -> n.getDestinataireId().equals(utilisateurId) &&
                        n.getType().equals(type.toString()))
                .sorted((n1, n2) -> n2.getDateCreation().compareTo(n1.getDateCreation()))
                .collect(Collectors.toList());
    }

    /**
     * Rechercher des notifications par mot-clé
     */
    public List<Notification> rechercherNotifications(String utilisateurId, String motCle) {
        String motCleLower = motCle.toLowerCase();

        return notifications.stream()
                .filter(n -> n.getDestinataireId().equals(utilisateurId) &&
                        (n.getTitre().toLowerCase().contains(motCleLower) ||
                                n.getMessage().toLowerCase().contains(motCleLower) ||
                                n.getType().toLowerCase().contains(motCleLower)))
                .sorted((n1, n2) -> n2.getDateCreation().compareTo(n1.getDateCreation()))
                .collect(Collectors.toList());
    }

    /**
     * Obtenir les statistiques des notifications
     */
    public String getStatistiquesNotifications(String utilisateurId) {
        List<Notification> userNotifications = getNotificationsUtilisateur(utilisateurId);

        if (userNotifications.isEmpty()) {
            return "Aucune notification pour cet utilisateur.";
        }

        long total = userNotifications.size();
        long lues = userNotifications.stream().filter(Notification::isLue).count();
        long nonLues = total - lues;

        // Compter par type
        long systeme = userNotifications.stream().filter(n -> n.getType().equals("SYSTEME")).count();
        long alertes = userNotifications.stream().filter(n -> n.getType().equals("ALERTE")).count();
        long films = userNotifications.stream().filter(n -> n.getType().equals("FILM")).count();
        long promotions = userNotifications.stream().filter(n -> n.getType().equals("PROMOTION")).count();
        long seances = userNotifications.stream().filter(n -> n.getType().equals("SEANCE")).count();

        StringBuilder sb = new StringBuilder();
        sb.append("=== STATISTIQUES DES NOTIFICATIONS ===\n");
        sb.append("Utilisateur: ").append(utilisateurId).append("\n");
        sb.append("Total: ").append(total).append(" notification(s)\n");
        sb.append(" Lues: ").append(lues).append("\n");
        sb.append(" Non lues: ").append(nonLues).append("\n");
        sb.append("\nRépartition par type:\n");
        sb.append(" Système: ").append(systeme).append("\n");
        sb.append("  Alertes: ").append(alertes).append("\n");
        sb.append(" Films: ").append(films).append("\n");
        sb.append("  Promotions: ").append(promotions).append("\n");
        sb.append(" Séances: ").append(seances).append("\n");

        if (total > 0) {
            int pourcentageLues = (int)((lues * 100) / total);
            sb.append("\nProgression: ").append(pourcentageLues).append("% lues\n");
        }

        return sb.toString();
    }

    /**
     * Formater une date de manière lisible
     */
    private String formaterDate(Date date) {
        if (date == null) return "N/A";
        return new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(date);
    }

    /**
     * Tester le contrôleur
     */
    public static void main(String[] args) {
        NotificationControleur controleur = NotificationControleur.getInstance();

        // Test des fonctionnalités
        System.out.println("=== TEST NOTIFICATION CONTROLEUR ===\n");

        // 1. Créer des notifications de test
        System.out.println("1. Création de notifications...");
        controleur.creerNotification("Test Info", "Ceci est un test", TypeNotification.INFO, "TEST001");
        controleur.creerNotification("Test Alerte", "Attention !", TypeNotification.ALERTE, "TEST001");
        controleur.creerNotification("Test Promotion", "Promotion spéciale", TypeNotification.PROMOTION, "TEST001");

        // 2. Lister les notifications
        System.out.println("\n2. Notifications de TEST001:");
        List<Notification> notifs = controleur.getNotificationsUtilisateur("TEST001");
        notifs.forEach(n -> System.out.println(" - " + n.getTitre() + " (" + n.getType() + ")"));

        // 3. Statistiques
        System.out.println("\n3. Statistiques:");
        System.out.println(controleur.getStatistiquesNotifications("TEST001"));

        // 4. Exporter
        System.out.println("\n4. Export:");
        System.out.println(controleur.exporterNotifications("TEST001"));
    }
}