package com.cinema.Composition;

/**
 * SingleTicket - Billet simple pour une séance
 */
public class SingleTicket extends TicketComponent {
    private String nomEvenement;
    private String place;
    private double prix;
    private String heure;

    // CONSTRUCTEUR PUBLIC - c'est celui que tu utilises
    public SingleTicket(String nomEvenement, String place, double prix, String heure) {
        this.nomEvenement = nomEvenement;
        this.place = place;
        this.prix = prix;
        this.heure = heure;
    }

    @Override
    public double getPrice() {
        return prix;
    }

    @Override
    public String getDescription() {
        return "Billet - " + nomEvenement + " | Place: " + place + " | Heure: " + heure;
    }

    @Override
    public String getType() {
        return "SINGLE";
    }

    // Getters
    public String getNomEvenement() { return nomEvenement; }
    public String getPlace() { return place; }
    public double getPrix() { return prix; }
    public String getHeure() { return heure; }

    @Override
    public String toString() {
        return getDescription() + " | Prix: " + prix + "€";
    }
}