package com.cinema;

import com.cinema.PricingStrategy;
import com.cinema.StudentPricing;
import com.cinema.StandardPricing;
import com.cinema.GroupPricing;
import com.cinema.Utilisateur;
import com.cinema.TicketComponent;

/**
 * ControleurTarification
 * Membre 4 - Contrôleur de tarification
 */
public class ControleurTarification {

    private PricingStrategy strategieCourante;

    public ControleurTarification() {
        this.strategieCourante = new StandardPricing(); // Par défaut
    }

    /**
     * Applique la stratégie de tarification actuelle
     */
    public double appliquerTarification(TicketComponent ticket, Utilisateur user) {
        return strategieCourante.calculatePrice(ticket, user);
    }

    /**
     * Change la stratégie de tarification
     */
    public void setStrategie(PricingStrategy strategie) {
        this.strategieCourante = strategie;
        System.out.println("✅ Stratégie changée: " + strategie.getStrategyName());
    }

    /**
     * Utilise la tarification étudiante
     */
    public void utiliserTarificationEtudiante() {
        setStrategie(new StudentPricing());
    }

    /**
     * Utilise la tarification étudiante stricte
     */
    public void utiliserTarificationEtudianteStricte() {
        setStrategie(new StudentPricing(true));
    }

    /**
     * Utilise la tarification de groupe
     */
    public void utiliserTarificationGroupe() {
        setStrategie(new GroupPricing());
    }

    /**
     * Utilise la tarification standard
     */
    public void utiliserTarificationStandard() {
        setStrategie(new StandardPricing());
    }

    /**
     * Affiche la stratégie actuelle
     */
    public void afficherStrategieCourante() {
        System.out.println("\n=== STRATÉGIE DE TARIFICATION ===");
        System.out.println("Nom: " + strategieCourante.getStrategyName());
        System.out.println("Description: " + strategieCourante.getDescription());
    }
}