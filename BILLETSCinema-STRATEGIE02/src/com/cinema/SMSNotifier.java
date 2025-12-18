package com.cinema;

import com.cinema.Reservation;
import com.cinema.Utilisateur;

/**
 * SMSNotifier - Envoie des notifications par SMS
 * Membre 6 - Patron Observateur (Implémentation concrète)
 *
 * Simule l'envoi de SMS pour les notifications de réservation
 */
public class SMSNotifier implements BookingObserver {

    // === ATTRIBUTS ===
    private String nom;
    private boolean actif;
    private String numeroTelephone;
    private String operateur; // Orange, Djezzy, Mobilis, etc.
    private int messagesEnvoyes;

    // === CONSTANTES ===
    private static final int LONGUEUR_MAX_SMS = 160;
    private static final String FORMAT_DATE = "dd/MM/yyyy HH:mm";

    // === CONSTRUCTEURS ===

    /**
     * Constructeur par défaut
     */
    public SMSNotifier() {
        this("SMS Notifier", "+213123456789", "Orange");
    }

    /**
     * Constructeur complet
     */
    public SMSNotifier(String nom, String numeroTelephone, String operateur) {
        this.nom = nom;
        this.numeroTelephone = numeroTelephone;
        this.operateur = operateur;
        this.actif = true;
        this.messagesEnvoyes = 0;
    }

    // === IMPLÉMENTATION DE L'INTERFACE ===

    @Override
    public void update(Reservation reservation, String eventType) {
        if (!actif) {
            System.out.println("📵 " + nom + " est désactivé");
            return;
        }

        switch (eventType) {
            case "RESERVATION_CREEE":
                envoyerSMSConfirmation(reservation);
                break;

            case "RESERVATION_ANNULEE":
                envoyerSMSAnnulation(reservation);
                break;

            case "RESERVATION_MODIFIEE":
                envoyerSMSModification(reservation);
                break;

            case "RAPPEL_SEANCE":
                envoyerSMSRappel(reservation);
                break;

            case "PAIEMENT_CONFIRME":
                envoyerSMSPaiement(reservation);
                break;

            default:
                envoyerSMSGenerique(reservation, eventType);
                break;
        }

        messagesEnvoyes++;
        loggerStatistiques();
    }

    @Override
    public String getObserverName() {
        return nom;
    }

    @Override
    public String getObserverType() {
        return "SMS";
    }

    // === MÉTHODES D'ENVOI DE SMS ===

    /**
     * Envoie un SMS de confirmation de réservation
     */
    private void envoyerSMSConfirmation(Reservation reservation) {
        Utilisateur user = reservation.getUtilisateur();
        String message = genererMessageConfirmation(reservation);
        String numero = getNumeroUtilisateur(user);

        System.out.println("📱 === ENVOI SMS DE CONFIRMATION ===");
        System.out.println("   À: " + numero);
        System.out.println("   Opérateur: " + operateur);
        System.out.println("   Message (" + message.length() + " caractères):");
        System.out.println("   \"" + message + "\"");
        System.out.println("   ✅ SMS envoyé avec succès!");

        // Simuler l'envoi réel
        simulerEnvoiSMS(numero, message);
    }

    /**
     * Envoie un SMS d'annulation
     */
    private void envoyerSMSAnnulation(Reservation reservation) {
        Utilisateur user = reservation.getUtilisateur();
        String message = genererMessageAnnulation(reservation);
        String numero = getNumeroUtilisateur(user);

        System.out.println("📱 === ENVOI SMS D'ANNULATION ===");
        System.out.println("   À: " + numero);
        System.out.println("   Message: " + message);

        simulerEnvoiSMS(numero, message);
    }

    /**
     * Envoie un SMS de modification
     */
    private void envoyerSMSModification(Reservation reservation) {
        Utilisateur user = reservation.getUtilisateur();
        String message = genererMessageModification(reservation);
        String numero = getNumeroUtilisateur(user);

        System.out.println("📱 === ENVOI SMS DE MODIFICATION ===");
        System.out.println("   À: " + numero);
        System.out.println("   Message: " + message);

        simulerEnvoiSMS(numero, message);
    }

    /**
     * Envoie un SMS de rappel (24h avant la séance)
     */
    private void envoyerSMSRappel(Reservation reservation) {
        Utilisateur user = reservation.getUtilisateur();
        String message = genererMessageRappel(reservation);
        String numero = getNumeroUtilisateur(user);

        System.out.println("⏰ === ENVOI SMS DE RAPPEL ===");
        System.out.println("   À: " + numero);
        System.out.println("   Message: " + message);

        simulerEnvoiSMS(numero, message);
    }

    /**
     * Envoie un SMS de confirmation de paiement
     */
    private void envoyerSMSPaiement(Reservation reservation) {
        Utilisateur user = reservation.getUtilisateur();
        String message = genererMessagePaiement(reservation);
        String numero = getNumeroUtilisateur(user);

        System.out.println("💳 === ENVOI SMS DE PAIEMENT ===");
        System.out.println("   À: " + numero);
        System.out.println("   Message: " + message);

        simulerEnvoiSMS(numero, message);
    }

    /**
     * Envoie un SMS générique
     */
    private void envoyerSMSGenerique(Reservation reservation, String eventType) {
        Utilisateur user = reservation.getUtilisateur();
        String message = "Notification: " + eventType + " - Réservation #" + reservation.getId();
        String numero = getNumeroUtilisateur(user);

        System.out.println("📱 === ENVOI SMS GÉNÉRIQUE ===");
        System.out.println("   À: " + numero);
        System.out.println("   Message: " + message);

        simulerEnvoiSMS(numero, message);
    }

    // === GÉNÉRATION DES MESSAGES ===

    /**
     * Génère un message de confirmation
     */
    private String genererMessageConfirmation(Reservation reservation) {
        StringBuilder sb = new StringBuilder();
        sb.append("✅ Cinéma: Réservation confirmée #").append(reservation.getId())
                .append(". Montant: ").append(reservation.getPrixTotal()).append("DA")
                .append(". Détails: billet électronique disponible.");

        return tronquerMessage(sb.toString());
    }

    /**
     * Génère un message d'annulation
     */
    private String genererMessageAnnulation(Reservation reservation) {
        StringBuilder sb = new StringBuilder();
        sb.append("❌ Cinéma: Réservation annulée #").append(reservation.getId())
                .append(". Remboursement en cours. Contact: 0540-12-34-56");

        return tronquerMessage(sb.toString());
    }

    /**
     * Génère un message de modification
     */
    private String genererMessageModification(Reservation reservation) {
        StringBuilder sb = new StringBuilder();
        sb.append("✏️ Cinéma: Réservation modifiée #").append(reservation.getId())
                .append(". Vérifiez vos nouveaux détails.");

        return tronquerMessage(sb.toString());
    }

    /**
     * Génère un message de rappel
     */
    private String genererMessageRappel(Reservation reservation) {
        StringBuilder sb = new StringBuilder();
        sb.append("⏰ Rappel: Votre séance a lieu demain!")
                .append(" Réservation #").append(reservation.getId())
                .append(". Présentez ce SMS à l'entrée.");

        return tronquerMessage(sb.toString());
    }

    /**
     * Génère un message de paiement
     */
    private String genererMessagePaiement(Reservation reservation) {
        StringBuilder sb = new StringBuilder();
        sb.append("💳 Paiement confirmé: ").append(reservation.getPrixTotal()).append("DA")
                .append(" pour réservation #").append(reservation.getId())
                .append(". Merci!");

        return tronquerMessage(sb.toString());
    }

    /**
     * Tronque le message si trop long pour un SMS
     */
    private String tronquerMessage(String message) {
        if (message.length() > LONGUEUR_MAX_SMS) {
            return message.substring(0, LONGUEUR_MAX_SMS - 3) + "...";
        }
        return message;
    }

    // === MÉTHODES UTILITAIRES ===

    /**
     * Récupère le numéro de téléphone de l'utilisateur
     */
    private String getNumeroUtilisateur(Utilisateur user) {
        // Dans un vrai système, le numéro serait stocké dans le profil
        // Pour la démo, on génère un numéro à partir de l'ID
        if (user.getEmail().contains("@")) {
            return "+2135" + (Math.abs(user.getEmail().hashCode()) % 90000000 + 10000000);
        }
        return "+213123456789"; // Numéro par défaut (Algérie)
    }

    /**
     * Simule l'envoi d'un SMS
     */
    private void simulerEnvoiSMS(String numero, String message) {
        try {
            // Simulation de délai d'envoi
            Thread.sleep(100);

            // Simulation de succès/échec aléatoire (95% de succès)
            boolean succes = Math.random() > 0.05;

            if (succes) {
                System.out.println("   📶 SMS délivré à " + numero);
            } else {
                System.out.println("   📵 Échec d'envoi à " + numero + " (réessai en cours...)");
                // Simuler une nouvelle tentative
                Thread.sleep(200);
                System.out.println("   ✅ SMS délivré après réessai");
            }

        } catch (InterruptedException e) {
            System.out.println("   ⚠️  Interruption lors de l'envoi du SMS");
        }
    }

    /**
     * Journalise les statistiques
     */
    private void loggerStatistiques() {
        if (messagesEnvoyes % 10 == 0) {
            System.out.println("\n📊 STATISTIQUES SMS:");
            System.out.println("   Total messages envoyés: " + messagesEnvoyes);
            System.out.println("   Opérateur: " + operateur);
            System.out.println("   Statut: " + (actif ? "ACTIF" : "INACTIF"));
        }
    }

    // === GETTERS & SETTERS ===

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) {
        this.actif = actif;
        System.out.println("📱 " + nom + " est maintenant " + (actif ? "ACTIF" : "INACTIF"));
    }

    public String getNumeroTelephone() { return numeroTelephone; }
    public void setNumeroTelephone(String numeroTelephone) {
        this.numeroTelephone = numeroTelephone;
    }

    public String getOperateur() { return operateur; }
    public void setOperateur(String operateur) {
        this.operateur = operateur;
    }

    public int getMessagesEnvoyes() { return messagesEnvoyes; }

    // === MÉTHODES DE GESTION ===

    /**
     * Réinitialise le compteur de messages
     */
    public void reinitialiserCompteur() {
        this.messagesEnvoyes = 0;
        System.out.println("📱 Compteur SMS réinitialisé");
    }

    /**
     * Teste la connexion à l'opérateur
     */
    public boolean testerConnexion() {
        System.out.println("📶 Test de connexion " + operateur + "...");
        try {
            Thread.sleep(300);
            boolean connecte = Math.random() > 0.1; // 90% de chance de succès
            System.out.println("   Connexion " + (connecte ? "✅ OK" : "❌ ÉCHEC"));
            return connecte;
        } catch (InterruptedException e) {
            return false;
        }
    }

    /**
     * Affiche les informations du notifier
     */
    public void afficherInfos() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         SMS NOTIFIER                ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║ Nom: %-30s ║\n", nom);
        System.out.printf("║ Numéro: %-28s ║\n", numeroTelephone);
        System.out.printf("║ Opérateur: %-25s ║\n", operateur);
        System.out.printf("║ Statut: %-28s ║\n", actif ? "✅ ACTIF" : "❌ INACTIF");
        System.out.printf("║ Messages envoyés: %-19s ║\n", messagesEnvoyes);
        System.out.printf("║ Type: %-29s ║\n", getObserverType());
        System.out.println("╚══════════════════════════════════════╝");
    }

    @Override
    public String toString() {
        return "SMSNotifier{" +
                "nom='" + nom + '\'' +
                ", numero='" + numeroTelephone + '\'' +
                ", operateur='" + operateur + '\'' +
                ", actif=" + actif +
                ", messages=" + messagesEnvoyes +
                '}';
    }
}