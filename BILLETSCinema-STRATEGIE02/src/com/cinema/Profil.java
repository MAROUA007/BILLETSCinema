package com.cinema;

/**
 * Profil
 * Membre 2 - Couche Modèle
 */
public class Profil {
    // TODO: ajouter attributs et méthodes
    // === TYPES DE PROFILS ===
    public static final String STANDARD = "Standard";
    public static final String ETUDIANT = "Étudiant";
    public static final String GROUPE = "Groupe";

    // === ATTRIBUTS ===
    private String id;
    private String type;
    private double reduction; // Pourcentage

    // === CONSTRUCTEUR ===
    public Profil(String id, String type, double reduction) {
        this.id = id;
        this.type = type;
        this.reduction = reduction;
    }

    // === GETTERS ===
    public String getId() { return id; }
    public String getType() { return type; }
    public double getReduction() { return reduction; }

    // === SETTERS ===
    public void setId(String id) { this.id = id; }
    public void setType(String type) { this.type = type; }
    public void setReduction(double reduction) { this.reduction = reduction; }

    // === MÉTHODES UTILES ===
    public double appliquerReduction(double prix) {
        return prix * (1 - reduction/100);
    }

    @Override
    public String toString() {
        return type + " (-" + reduction + "%)";
    }
}
