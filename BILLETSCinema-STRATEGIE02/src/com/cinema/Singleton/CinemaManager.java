package com.cinema.Singleton;

import com.cinema.Modele.Film;
import com.cinema.Modele.Salle;
import com.cinema.Modele.Seance;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;
/**
 * CinemaManager
 * Singleton - Membre 1
 */
public class CinemaManager {
    // TODO: ajouter attributs et méthodes
    // === SINGLETON PATTERN ===
    private static CinemaManager instance;

    // === ATTRIBUTS ===

    private List<Film> films;
    private List<Seance> seances;
    private List<Salle> salles;

    // === CONSTRUCTEUR PRIVÉ ===
    // Initialise :
    //la liste des films
    //la liste des séances
    //la liste des salles
    private CinemaManager() {
        films = new ArrayList<>();
        seances = new ArrayList<>();
        salles = new ArrayList<>();
        initialiserDonneesExemple();
    }

    private void initialiserDonneesExemple() {
    }


    // === MÉTHODE D'ACCÈS UNIQUE ===


    //------------------------------------
    //Point d’accès unique à l’instance
    //Crée l’objet une seule fois
    //Toujours la même instance retournée
    //------------------------------------------
    public static CinemaManager getInstance() {
        if (instance == null) {
            instance = new CinemaManager();
        }
        return instance;
    }

    // === INITIALISATION AVEC DONNÉES D'EXEMPLE ===
    private void initialiserDonnesExemple() {
        // Créer 3 salles
        salles.add(new Salle("S1", 1, 100, "Standard"));
        salles.add(new Salle("S2", 2, 80, "3D"));
        salles.add(new Salle("S3", 3, 120, "IMAX"));

        // Créer 3 films
        Film film1 = new Film("F1", "Inception", "Christopher Nolan", 148, "Sci-Fi", "Un voleur qui entre dans les rêves");
        Film film2 = new Film("F2", "The Dark Knight", "Christopher Nolan", 152, "Action", "Batman contre le Joker");
        Film film3 = new Film("F3", "Interstellar", "Christopher Nolan", 169, "Sci-Fi", "Voyage à travers un trou de ver");

        films.add(film1);
        films.add(film2);
        films.add(film3);

        // Créer 3 séances
        Date maintenant = new Date();
        long deuxHeures = 2 * 60 * 60 * 1000; // 2 heures en millisecondes

        seances.add(new Seance("SC1", film1, new Date(maintenant.getTime() + deuxHeures), salles.get(0), 1200));
        seances.add(new Seance("SC2", film2, new Date(maintenant.getTime() + deuxHeures * 2), salles.get(1), 1450));
        seances.add(new Seance("SC3", film3, new Date(maintenant.getTime() + deuxHeures * 3), salles.get(2), 1650));
    }

    // === MÉTHODES D'ACCÈS AUX DONNÉES ===
    public List<Film> getFilms() {
        return new ArrayList<>(films); // Retourne une copie POUR empecher les modifications directes
    }

    public List<Seance> getSeances() {
        return new ArrayList<>(seances);
    }

    public List<Salle> getSalles() {
        return new ArrayList<>(salles);
    }

    // === MÉTHODES MÉTIER  (recherche) ===
    public Film trouverFilmParId(String id) {
        for (Film film : films) {
            if (film.getId().equals(id)) {
                return film;
            }
        }
        return null;
    }

    public Seance trouverSeanceParId(String id) {
        for (Seance seance : seances) {
            if (seance.getId().equals(id)) {
                return seance;
            }
        }
        return null;
    }


    public boolean verifierDisponibilite(String seanceId, int nombrePlaces) {
        Seance seance = trouverSeanceParId(seanceId);
        if (seance != null) { // chercher les seance puis comarer les places dispo
            return seance.getPlacesDisponibles() >= nombrePlaces;
        }
        return false;
    }

    public boolean reserverPlaces(String seanceId, int nombrePlaces) {
        Seance seance = trouverSeanceParId(seanceId);
        // verfier que la seance existe
        if (seance != null && seance.reserverPlaces(nombrePlaces)) {
            System.out.println(  nombrePlaces + " places réservées pour " + seance.getFilm().getTitre());
            return true;
        }
        // dans le cas ou y a plus de place
        System.out.println(" Échec de réservation pour " + seanceId);
        return false;
    }

    public void ajouterFilm(Film film) {
        films.add(film);
        System.out.println(" Film ajouté : " + film.getTitre());
    }

    public void ajouterSeance(Seance seance) {
        seances.add(seance);
        System.out.println(" Séance ajoutée : " + seance);
    }

    // === STATISTIQUES ===
    public void afficherStatistiques() {
        System.out.println("=== STATISTIQUES CINÉMA ===");
        System.out.println("Films : " + films.size());
        System.out.println("Salles : " + salles.size());
        System.out.println("Séances : " + seances.size());

        int totalPlaces = 0;
        int placesDispo = 0;
        for (Seance s : seances) {
            totalPlaces += s.getSalle().getCapacite();
            placesDispo += s.getPlacesDisponibles();
        }
        System.out.println("Places totales : " + totalPlaces);
        System.out.println("Places disponibles : " + placesDispo);
        System.out.println("Places réservées : " + (totalPlaces - placesDispo));
    }
}
