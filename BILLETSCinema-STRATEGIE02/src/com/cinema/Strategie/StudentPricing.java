package com.cinema.Strategie;

import com.cinema.Composition.TicketComponent;
import com.cinema.Modele.Utilisateur;

/**
 * StudentPricing - Stratégie de tarification pour les étudiants
 * Membre 4 - Patron Stratégie
 *
 * Applique une réduction étudiante de 30% sur le prix de base
 * Vérifie que l'utilisateur a un profil étudiant valide
 */
public class StudentPricing implements PricingStrategy {

    // === CONSTANTES ===
    private static final double REDUCTION_ETUDIANT = 0.30; // 30% de réduction
    private static final String PROFIL_ETUDIANT = "ETUDIANT";

    // === ATTRIBUTS ===
    private boolean verificationStricte; // Si true, vérifie la carte étudiante
    private String nomUniversite;        // Université spécifique (optionnel)

    // === CONSTRUCTEURS ===

    /**
     * Constructeur par défaut (vérification standard)
     */
    public StudentPricing() {
        this.verificationStricte = false;
        this.nomUniversite = null;
    }

    /**
     * Constructeur avec vérification stricte
     * @param verificationStricte Si true, vérifie des critères supplémentaires
     */
    public StudentPricing(boolean verificationStricte) {
        this.verificationStricte = verificationStricte;
        this.nomUniversite = null;
    }

    /**
     * Constructeur avec université spécifique
     * @param nomUniversite Nom de l'université pour restriction
     */
    public StudentPricing(String nomUniversite) {
        this.verificationStricte = true;
        this.nomUniversite = nomUniversite;
    }

    // === IMPLÉMENTATION DE L'INTERFACE ===

    @Override
    public double calculatePrice(TicketComponent ticket, Utilisateur user) {
        // 1. Vérifier si l'utilisateur est éligible
        if (!estEligible(user)) {
            System.out.println("  L'utilisateur n'est pas éligible à la tarification étudiante");
            return ticket.getPrice(); // Prix normal
        }

        // 2. Calculer le prix avec réduction
        double prixBase = ticket.getPrice();
        double prixReduit = prixBase * (1 - REDUCTION_ETUDIANT);

        // 3. Arrondir à 2 décimales
        prixReduit = Math.round(prixReduit * 100.0) / 100.0;

        // 4. Journaliser l'application de la réduction
        loggerReduction(ticket, user, prixBase, prixReduit);

        return prixReduit;
    }

    @Override
    public String getStrategyName() {
        return "TARIFICATION ÉTUDIANT";
    }

    @Override
    public String getDescription() {
        String desc = "Réduction étudiante de " + (REDUCTION_ETUDIANT * 100) + "%";
        if (nomUniversite != null) {
            desc += " (réservée à " + nomUniversite + ")";
        }
        if (verificationStricte) {
            desc += " [vérification stricte activée]";
        }
        return desc;
    }


    /**
     * Vérifie si l'utilisateur est éligible à la tarification étudiante
     */
    public boolean estEligible(Utilisateur user) {
        if (user == null) {
            return false;
        }

        // 1. Vérifier le profil
        if (!user.getProfil().getType().equalsIgnoreCase(PROFIL_ETUDIANT)) {
            return false;
        }

        // 2. Vérification stricte (si activée)
        if (verificationStricte) {
            return verifierCriteresStricts(user);
        }

        return true;
    }

    /**
     * Vérifie les critères stricts pour les étudiants
     */
    private boolean verifierCriteresStricts(Utilisateur user) {
        // 1. Vérifier l'âge (doit être entre 18 et 26 ans)
        if (!verifierAgeEtudiant(user)) {
            return false;
        }

        // 2. Vérifier l'université (si spécifiée)
        if (nomUniversite != null && !nomUniversite.isEmpty()) {
            if (!verifierUniversite(user)) {
                return false;
            }
        }

        // 3. Vérifier la validité de la carte étudiante (simulée)
        if (!verifierCarteEtudiante(user)) {
            return false;
        }

        return true;
    }

    /**
     * Vérifie l'âge de l'étudiant (simulé)
     */
    private boolean verifierAgeEtudiant(Utilisateur user) {
        // Simulation : extraire l'âge du nom d'utilisateur ou autre
        String email = user.getEmail();
        // Dans un vrai système, on aurait une propriété 'age' ou 'dateNaissance'
        return true; // Pour la démo, on accepte toujours
    }

    /**
     * Vérifie l'université de l'étudiant
     */
    private boolean verifierUniversite(Utilisateur user) {
        // Vérifie si l'email contient le domaine de l'université
        String email = user.getEmail();
        String domaineAttendu = nomUniversite.toLowerCase().replace(" ", "") + ".edu";
        return email.toLowerCase().contains(domaineAttendu);
    }

    /**
     * Vérifie la validité de la carte étudiante (simulée)
     */
    private boolean verifierCarteEtudiante(Utilisateur user) {
        // Simulation : vérifie si l'ID utilisateur commence par "ETU"
        return user.getId().startsWith("ETU") || user.getId().contains("ETUDIANT");
    }

    // === MÉTHODES DE JOURNALISATION ===

    /**
     * Journalise l'application de la réduction
     */
    private void loggerReduction(TicketComponent ticket, Utilisateur user,
                                 double prixBase, double prixReduit) {
        System.out.println("  APPLICATION RÉDUCTION ÉTUDIANT");
        System.out.println("   Étudiant: " + user.getNom());
        System.out.println("   Billet: " + ticket.getType());
        System.out.println("   Prix initial: " + prixBase + "DA");
        System.out.println("   Réduction: " + (REDUCTION_ETUDIANT * 100) + "%");
        System.out.println("   Prix final: " + prixReduit + "DA");
        System.out.println("   Économie: " + (prixBase - prixReduit) + "DA");
    }

    // === MÉTHODES DE GESTION ===

    /**
     * Active/désactive la vérification stricte
     */
    public void setVerificationStricte(boolean verificationStricte) {
        this.verificationStricte = verificationStricte;
    }

    /**
     * Définit l'université pour restriction
     */
    public void setNomUniversite(String nomUniversite) {
        this.nomUniversite = nomUniversite;
        this.verificationStricte = true; // Active automatiquement la vérification stricte
    }

    /**
     * Retourne le taux de réduction
     */
    public double getTauxReduction() {
        return REDUCTION_ETUDIANT;
    }

    /**
     * Retourne le montant de la réduction pour un prix donné
     */
    public double calculerMontantReduction(double prixBase) {
        return prixBase * REDUCTION_ETUDIANT;
    }

    // === MÉTHODES STATIQUES UTILES ===

    /**
     * Crée une stratégie étudiante avec vérification standard
     */
    public static StudentPricing createStandard() {
        return new StudentPricing();
    }

    /**
     * Crée une stratégie étudiante avec vérification stricte
     */
    public static StudentPricing createStrict() {
        return new StudentPricing(true);
    }

    /**
     * Crée une stratégie étudiante pour une université spécifique
     */
    public static StudentPricing createForUniversity(String universite) {
        return new StudentPricing(universite);
    }

    // === MÉTHODES D'AFFICHAGE ===

    @Override
    public String toString() {
        return "StudentPricing{" +
                "réduction=" + (REDUCTION_ETUDIANT * 100) + "%" +
                ", vérificationStricte=" + verificationStricte +
                (nomUniversite != null ? ", université='" + nomUniversite + "'" : "") +
                '}';
    }

    /**
     * Affiche les détails de la stratégie
     */
    public void afficherDetails() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     STRATÉGIE ÉTUDIANT              ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║ Réduction: %-25s ║\n", (REDUCTION_ETUDIANT * 100) + "%");
        System.out.printf("║ Vérification: %-23s ║\n",
                verificationStricte ? "STRICTE" : "STANDARD");
        if (nomUniversite != null) {
            System.out.printf("║ Université: %-24s ║\n", nomUniversite);
        }
        System.out.println("║ Conditions:                         ║");
        System.out.println("║ • Profil: ÉTUDIANT                  ║");
        if (verificationStricte) {
            System.out.println("║ • Âge: 18-26 ans                    ║");
            System.out.println("║ • Carte étudiante valide           ║");
        }
        System.out.println("╚══════════════════════════════════════╝");
    }

    /**
     * PricingStrategy - Interface pour les stratégies de tarification
     * Membre 4 - Patron Stratégie
     */
    public static interface PricingStrategy {

        /**
         * Calcule le prix final d'un billet pour un utilisateur donné
         * @param ticket Le billet ou forfait à tarifier
         * @param user L'utilisateur qui achète
         * @return Le prix final après application de la stratégie
         */
        double calculatePrice(TicketComponent ticket, Utilisateur user);

        /**
         * Retourne le nom de la stratégie
         */
        String getStrategyName();

        /**
         * Retourne une description de la stratégie
         */
        String getDescription();
    }
}