package com.cinema.Composition;

import java.util.ArrayList;
import java.util.List;

/**
 * TicketPackage - Forfait de billets (Composite)
 */
public class TicketPackage extends TicketComponent {
    private String nomForfait;
    private double reduction; // en pourcentage
    private List<TicketComponent> composants;

    public String getNomForfait() {
        return nomForfait;
    }

    public TicketPackage(String nomForfait, double reduction) {
        this.nomForfait = nomForfait;
        this.reduction = reduction;
        this.composants = new ArrayList<>();
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (TicketComponent comp : composants) {
            total += comp.getPrice();
        }
        return total * (1 - reduction/100);
    }

    @Override
    public String getDescription() {
        return "Forfait " + nomForfait + " (" + reduction + "% de réduction) - "
                + composants.size() + " billets";
    }

    @Override
    public String getType() {
        return "PACKAGE";
    }

    public double getReduction() {
        return reduction;
    }

    public List<TicketComponent> getComposants() {
        return composants;
    }

    @Override
    public void addComponent(TicketComponent component) {
        composants.add(component);
    }

    @Override
    public void removeComponent(TicketComponent component) {
        composants.remove(component);
    }

    @Override
    public void display() {
        System.out.println("=== FORFAIT " + nomForfait.toUpperCase() + " ===");
        System.out.println("Réduction: " + reduction + "%");
        System.out.println("Contenu:");
        for (int i = 0; i < composants.size(); i++) {
            System.out.print("  " + (i+1) + ". ");
            composants.get(i).display();
        }
        System.out.println("Prix total avec réduction: " + getPrice() + "€");
    }
}