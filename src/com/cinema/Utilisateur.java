package com.cinema;

/**
 * Utilisateur
 * Membre 2 - Couche Modèle
 */
public class Utilisateur {
    // TODO: ajouter attributs et méthodes
    // === ATTRIBUTS ===
    private String id;
    private String nom;
    private String email;
    private String motDePasse;
    private Profil profil;

    // === CONSTRUCTEUR ===
    public Utilisateur(String id, String nom, String email, String motDePasse, Profil profil) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.profil = profil;
    }

    // === GETTERS ===
    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getMotDePasse() { return motDePasse; }
    public Profil getProfil() { return profil; }

    // === SETTERS ===
    public void setId(String id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setEmail(String email) { this.email = email; }
    public void setMotDePasse(String mdp) { this.motDePasse = mdp; }
    public void setProfil(Profil profil) { this.profil = profil; }

    // === MÉTHODES MÉTIER ===
    public boolean verifierMotDePasse(String mdp) {
        return this.motDePasse.equals(mdp);
    }

    @Override
    public String toString() {
        return nom + " (" + email + ") - " + profil.getType();
    }
}
