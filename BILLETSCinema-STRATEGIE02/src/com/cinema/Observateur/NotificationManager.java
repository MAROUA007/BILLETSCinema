package com.cinema.Observateur;

import com.cinema.Modele.Notification;
import com.cinema.Modele.Utilisateur;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * NotificationManager - Gère l'historique des notifications (CORRIGÉ)
 */
public class NotificationManager {

    // Types de statut
    public enum StatutNotification {
        EN_ATTENTE,
        ENVOYEE,
        LUE,
        ECHEC,
        EXPIREE
    }

    private static NotificationManager instance;
    private List<Notification> historiqueNotifications;

    private NotificationManager() {
        this.historiqueNotifications = new ArrayList<>();
        initialiserNotificationsTest();
    }

    public static NotificationManager getInstance() {
        if (instance == null) {
            instance = new NotificationManager();
        }
        return instance;
    }

    private void initialiserNotificationsTest() {
        // Notifications de test
        historiqueNotifications.add(new Notification(
                "NOTIF_001",
                "Bienvenue",
                "Bienvenue dans le système de cinéma",
                "SYSTEME",
                new Date(),
                false,
                "USER001",
                null
        ));

        historiqueNotifications.add(new Notification(
                "NOTIF_002",
                "Nouveau film",
                "Le film 'Avatar 2' est maintenant disponible",
                "FILM",
                new Date(),
                true,
                "USER001",
                new Date()
        ));
    }

    /**
     * Ajoute une notification à l'historique
     */
    public void ajouterNotification(Notification notification) {
        historiqueNotifications.add(notification);
        System.out.println("Notification ajoutée à l'historique: " + notification.getId());
    }

    /**
     * Récupère toutes les notifications d'un utilisateur
     */
    public List<Notification> getNotificationsUtilisateur(String userId) {
        return historiqueNotifications.stream()
                .filter(n -> n.getDestinataireId() != null && n.getDestinataireId().equals(userId))
                .collect(Collectors.toList());
    }

    /**
     * Récupère toutes les notifications d'un utilisateur (Utilisateur object)
     */
    public List<Notification> getNotificationsUtilisateur(Utilisateur user) {
        if (user == null) return new ArrayList<>();
        return getNotificationsUtilisateur(user.getId());
    }

    /**
     * Récupère les notifications non lues d'un utilisateur
     */
    public List<Notification> getNotificationsNonLues(String userId) {
        return historiqueNotifications.stream()
                .filter(n -> n.getDestinataireId() != null &&
                        n.getDestinataireId().equals(userId) &&
                        !n.isLue())
                .collect(Collectors.toList());
    }

    public List<Notification> getNotificationsNonLues(Utilisateur user) {
        if (user == null) return new ArrayList<>();
        return getNotificationsNonLues(user.getId());
    }

    /**
     * Marque toutes les notifications comme lues pour un utilisateur
     */
    public void marquerToutesCommeLues(String userId) {
        Date maintenant = new Date();
        historiqueNotifications.stream()
                .filter(n -> n.getDestinataireId() != null &&
                        n.getDestinataireId().equals(userId) &&
                        !n.isLue())
                .forEach(n -> {
                    n.setLue(true);
                    n.setDateLecture(maintenant);
                });
        System.out.println(" Toutes les notifications marquées comme lues pour l'utilisateur " + userId);
    }

    public void marquerToutesCommeLues(Utilisateur user) {
        if (user != null) {
            marquerToutesCommeLues(user.getId());
        }
    }

    /**
     * Supprime les notifications expirées (plus de 30 jours)
     */
    public void nettoyerNotificationsExpirees() {
        int avant = historiqueNotifications.size();
        Date dateLimite = new Date(System.currentTimeMillis() - (30L * 24 * 60 * 60 * 1000));

        historiqueNotifications.removeIf(n -> {
            if (n.getDateCreation() == null) return false;
            return n.getDateCreation().before(dateLimite);
        });

        int apres = historiqueNotifications.size();
        int supprimees = avant - apres;
        if (supprimees > 0) {
            System.out.println(" " + supprimees + " notification(s) expirée(s) supprimée(s)");
        }
    }

    /**
     * Vérifie si une notification est expirée
     */
    public boolean estExpiree(Notification notification) {
        if (notification.getDateCreation() == null) return false;
        Date dateLimite = new Date(System.currentTimeMillis() - (30L * 24 * 60 * 60 * 1000));
        return notification.getDateCreation().before(dateLimite);
    }

    /**
     * Statistiques des notifications
     */
    public void afficherStatistiques() {
        long total = historiqueNotifications.size();
        long lues = historiqueNotifications.stream().filter(Notification::isLue).count();
        long nonLues = total - lues;

        // Compter par type
        long systeme = historiqueNotifications.stream().filter(n -> "SYSTEME".equals(n.getType())).count();
        long alertes = historiqueNotifications.stream().filter(n -> "ALERTE".equals(n.getType())).count();
        long films = historiqueNotifications.stream().filter(n -> "FILM".equals(n.getType())).count();
        long promotions = historiqueNotifications.stream().filter(n -> "PROMOTION".equals(n.getType())).count();

        System.out.println("\n STATISTIQUES DES NOTIFICATIONS:");
        System.out.println("   Total: " + total);
        System.out.println("    Lues: " + lues);
        System.out.println("    Non lues: " + nonLues);
        System.out.println("    Système: " + systeme);
        System.out.println("     Alertes: " + alertes);
        System.out.println("    Films: " + films);
        System.out.println("     Promotions: " + promotions);

        if (total > 0) {
            int pourcentageLues = (int) ((lues * 100) / total);
            System.out.println("   Taux de lecture: " + pourcentageLues + "%");
        }
    }

    /**
     * Affiche l'historique des notifications
     */
    public void afficherHistorique() {
        System.out.println("\n HISTORIQUE DES NOTIFICATIONS (" + historiqueNotifications.size() + "):");
        if (historiqueNotifications.isEmpty()) {
            System.out.println("   Aucune notification dans l'historique.");
            return;
        }

        for (int i = 0; i < historiqueNotifications.size(); i++) {
            Notification notif = historiqueNotifications.get(i);
            System.out.printf("%3d. [%s] %s - %s\n",
                    i + 1,
                    notif.isLue() ? "" : "",
                    notif.getTitre(),
                    new java.text.SimpleDateFormat("dd/MM HH:mm").format(notif.getDateCreation()));
        }
    }

    /**
     * Affiche un résumé d'une notification
     */
    public void afficherResume(Notification notification) {
        if (notification == null) return;

        String statut = notification.isLue() ? " Lue" : " Non lue";
        String dateFormat = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(notification.getDateCreation());

        System.out.printf("    %s | %s | %s\n",
                notification.getTitre(),
                dateFormat,
                statut);
    }

    /**
     * Récupère une notification par son ID
     */
    public Notification getNotificationById(String id) {
        return historiqueNotifications.stream()
                .filter(n -> n.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Supprime une notification par son ID
     */
    public boolean supprimerNotification(String id) {
        Notification notification = getNotificationById(id);
        if (notification != null) {
            historiqueNotifications.remove(notification);
            System.out.println("  Notification supprimée: " + id);
            return true;
        }
        return false;
    }

    /**
     * Nombre total de notifications
     */
    public int getNombreNotifications() {
        return historiqueNotifications.size();
    }

    /**
     * Nombre de notifications non lues pour un utilisateur
     */
    public int getNombreNotificationsNonLues(String userId) {
        return (int) historiqueNotifications.stream()
                .filter(n -> n.getDestinataireId() != null &&
                        n.getDestinataireId().equals(userId) &&
                        !n.isLue())
                .count();
    }

    /**
     * Crée et ajoute une nouvelle notification
     */
    public Notification creerNotification(String titre, String message, String type, String destinataireId) {
        String id = "NOTIF_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 1000);
        Notification notification = new Notification(
                id,
                titre,
                message,
                type,
                new Date(),
                false,
                destinataireId,
                null
        );

        ajouterNotification(notification);
        return notification;
    }
}