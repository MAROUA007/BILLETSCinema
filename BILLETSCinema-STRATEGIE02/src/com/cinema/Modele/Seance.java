package com.cinema.Modele;

import java.util.Date ;

/**
 * Seance
 * Membre 1 - Couche Modèle
 */
public class Seance {
    // cette classe sert à l'affichage des info de la séance ( quel film? le prix , places dispo...)
    // === ATTRIBUTS ===
    private String id;
    private Film film;
    private Date horaire;
    private Salle salle;
    private double prix;
    private int placesDisponibles;

    // === CONSTRUCTEUR ===
    public Seance(String id, Film film, Date horaire, Salle salle, double prix) {
        this.id = id;
        this.film = film;
        this.horaire = horaire;
        this.salle = salle;
        this.prix = prix;
        this.placesDisponibles = salle.getCapacite();
    }

    // === GETTERS ===
    public String getId() { return id; }
    public Film getFilm() { return film; }
    public Date getHoraire() { return horaire; }
    public Salle getSalle() { return salle; }
    public double getPrix() { return prix; }
    public int getPlacesDisponibles() { return placesDisponibles; }

    // === SETTERS ===
    public void setId(String id) { this.id = id; }
    public void setFilm(Film film) { this.film = film; }
    public void setHoraire(Date horaire) { this.horaire = horaire; }
    public void setSalle(Salle salle) { this.salle = salle; }
    public void setPrix(double prix) { this.prix = prix; }
    public void setPlacesDisponibles(int places) { this.placesDisponibles = places; }

    // === MÉTHODES MÉTIER ===
    public boolean reserverPlaces(int nombre) {
        if (nombre <= placesDisponibles) {
            placesDisponibles -= nombre;
            return true;
        }
        return false;
    }

    public void libererPlaces(int nombre) {
        placesDisponibles += nombre;
        // Ne pas dépasser la capacité
        if (placesDisponibles > salle.getCapacite()) {
            placesDisponibles = salle.getCapacite();
        }
    }

    @Override
    public String toString() {
        return film.getTitre() + " - " + horaire + " - " + salle.getNumero() + " - " + prix + "DA";
    }
}
