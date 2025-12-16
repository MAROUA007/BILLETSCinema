package com.cinema;

/**
 * Film
 * Membre 1 - Couche Modèle
 */
public class Film {
    // cette classe sert a l'affichage des information des film ( titre, realisateur, catégorie ...)
    // === ATTRIBUTS ===
    private String id;
    private String titre;
    private String realisateur;
    private int duree; // en minutes
    private String genre;
    private String description;

    // === CONSTRUCTEUR ===
    public Film(String id, String titre, String realisateur, int duree, String genre, String description) {
        this.id = id;
        this.titre = titre;
        this.realisateur = realisateur;
        this.duree = duree;
        this.genre = genre;
        this.description = description;
    }

    // === GETTERS ===
    public String getId() { return id; }
    public String getTitre() { return titre; }
    public String getRealisateur() { return realisateur; }
    public int getDuree() { return duree; }
    public String getGenre() { return genre; }
    public String getDescription() { return description; }

    // === SETTERS ===
    public void setId(String id) { this.id = id; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setRealisateur(String realisateur) { this.realisateur = realisateur; }
    public void setDuree(int duree) { this.duree = duree; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setDescription(String description) { this.description = description; }

    // === MÉTHODE UTILE ===
    // affichage du film
    @Override
    public String toString() {
        return titre + " (" + duree + " min) - " + realisateur;
    }
}
