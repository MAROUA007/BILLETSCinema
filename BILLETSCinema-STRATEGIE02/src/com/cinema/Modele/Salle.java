package com.cinema.Modele;

/**
 * Salle
 * Membre 1 - Couche Modèle
 */
public class Salle {
    // cette classe sert a l'affichage des info des salle (num capacité type )
    // === ATTRIBUTS ===
    private String id;
    private int numero;
    private int capacite;
    private String type; // Standard, 3D, IMAX

    // === CONSTRUCTEUR ===
    public Salle(String id, int numero, int capacite, String type) {
        this.id = id;
        this.numero = numero;
        this.capacite = capacite;
        this.type = type;
    }

    // === GETTERS ===
    public String getId() { return id; }
    public int getNumero() { return numero; }
    public int getCapacite() { return capacite; }
    public String getType() { return type; }

    // === SETTERS ===
    public void setId(String id) { this.id = id; }
    public void setNumero(int numero) { this.numero = numero; }
    public void setCapacite(int capacite) { this.capacite = capacite; }
    public void setType(String type) { this.type = type; }

    // affichage de la salle
    @Override
    public String toString() {
        return "Salle " + numero + " (" + type + ") - " + capacite + " places";
    }
}
