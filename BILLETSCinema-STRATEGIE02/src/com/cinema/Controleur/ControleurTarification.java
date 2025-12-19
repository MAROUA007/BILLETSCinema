package com.cinema.Controleur;

import com.cinema.Strategie.StudentPricing;
import com.cinema.Strategie.StandardPricing;
import com.cinema.Strategie.GroupPricing;
import com.cinema.Modele.Utilisateur;
import com.cinema.Composition.TicketComponent;

/**
 * ControleurTarification
 * Membre 4 - Contrôleur de tarification
 */
public class ControleurTarification {

    private StudentPricing.PricingStrategy strategieCourante;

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
    public void setStrategie(StudentPricing.PricingStrategy strategie) {
        this.strategieCourante = strategie;
        System.out.println(" Stratégie changée: " + strategie.getStrategyName());
    }

    /**
     * Utilise la tarification étudiante
     */
    public void utiliserTarificationEtudiante() {
        setStrategie((StudentPricing.PricingStrategy) new StudentPricing());
    }

    /**
     * Utilise la tarification étudiante stricte
     */
    public void utiliserTarificationEtudianteStricte() {
        setStrategie((StudentPricing.PricingStrategy) new StudentPricing(true));
    }

    /**
     * Utilise la tarification de groupe
     */
    public void utiliserTarificationGroupe() {
        setStrategie((StudentPricing.PricingStrategy) new GroupPricing());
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