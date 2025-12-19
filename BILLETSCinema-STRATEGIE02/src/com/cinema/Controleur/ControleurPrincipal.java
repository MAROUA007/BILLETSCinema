package com.cinema.Controleur;

import com.cinema.Singleton.CinemaManager;
import com.cinema.Modele.Film;
import com.cinema.Modele.Seance;
import com.cinema.Modele.Salle;
import java.util.List;
/**
 * ControleurPrincipal
 * Membre 1 - Contrôleur
 */

public class ControleurPrincipal {
    // Le contrôleur ne crée pas les données, il les manipule via le manager
    private CinemaManager cinemaManager;

    //Récupère l’instance unique du CinemaManager
    public ControleurPrincipal() {
        cinemaManager = CinemaManager.getInstance();
    }

    // === MÉTHODES D'AFFICHAGE ===
    public void afficherFilms() { // afficher la liste des films dispo
        List<Film> films = cinemaManager.getFilms();
        System.out.println("\n=== FILMS DISPONIBLES ===");
        for (int i = 0; i < films.size(); i++) {
            System.out.println((i+1) + ". " + films.get(i));
        }
    }

    public void afficherSeances() {// nb de places dispo
        List<Seance> seances = cinemaManager.getSeances();
        System.out.println("\n=== SÉANCES ===");
        for (Seance s : seances) {
            System.out.println("• " + s + " - " + s.getPlacesDisponibles() + " places dispo");
        }
    }

    public void afficherSalles() {
        List<Salle> salles = cinemaManager.getSalles();
        System.out.println("\n=== SALLES ===");
        for (Salle s : salles) {
            System.out.println("• " + s);
        }
    }

    // === MÉTHODES MÉTIER (actions utilisateur)===
    public boolean reserver(String seanceId, int places) {
        return cinemaManager.reserverPlaces(seanceId, places);
    }

    public boolean verifierDisponibilite(String seanceId, int places) {
        return cinemaManager.verifierDisponibilite(seanceId, places);
    }

    // === MÉTHODE DE TEST (à voir si temporaire)  ===
    public void tester() {
        System.out.println(" TEST DU CONTRÔLEUR PRINCIPAL ");
        afficherFilms();
        afficherSeances();
        afficherSalles();

        // Test de réservation
        System.out.println("\n TEST DE RÉSERVATION :");
        boolean dispo = verifierDisponibilite("SC1", 2);
        System.out.println("2 places dispo pour SC1 ? " + dispo);

        if (dispo) {
            boolean reserve = reserver("SC1", 2);
            System.out.println("Réservation réussie ? " + reserve);
        }

        cinemaManager.afficherStatistiques();
    }

}
