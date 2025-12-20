package com.cinema.Controleur;

import com.cinema.Modele.Film;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Contrôleur pour la gestion des films
 * Gère les opérations CRUD et la logique métier des films
 */
public class ControleurFilm {

    // Liste des films (remplacer par base de données si nécessaire)
    private List<Film> films;
    private static int dernierId = 0;

    // === CONSTRUCTEUR ===
    public ControleurFilm() {
        films = new ArrayList<>();
        initialiserFilmsExemple();
    }

    // === MÉTHODES CRUD PRINCIPALES ===

    /**
     * Ajouter un nouveau film
     * @return true si l'ajout est réussi, false sinon
     */
    public boolean ajouterFilm(String titre, String realisateur, int duree, String genre, String description) {
        // Validation des données
        if (titre == null || titre.trim().isEmpty() ||
                realisateur == null || realisateur.trim().isEmpty() ||
                duree <= 0 || genre == null || genre.trim().isEmpty()) {
            return false;
        }

        // Vérifier si le film existe déjà
        if (filmExiste(titre, realisateur)) {
            return false;
        }

        // Générer un ID unique
        String id = genererId();

        // Créer et ajouter le film
        Film nouveauFilm = new Film(id, titre.trim(), realisateur.trim(),
                duree, genre.trim(), description != null ? description.trim() : "");
        films.add(nouveauFilm);
        return true;
    }

    /**
     * Ajouter un film avec un objet Film
     */
    public boolean ajouterFilm(Film film) {
        if (film == null || filmExiste(film.getTitre(), film.getRealisateur())) {
            return false;
        }

        // S'assurer que le film a un ID
        if (film.getId() == null || film.getId().trim().isEmpty()) {
            film.setId(genererId());
        }

        films.add(film);
        return true;
    }

    /**
     * Récupérer un film par son ID
     * @return le Film ou null si non trouvé
     */
    public Film getFilmParId(String id) {
        if (id == null) return null;

        for (Film film : films) {
            if (film.getId().equals(id)) {
                return film;
            }
        }
        return null;
    }

    /**
     * Modifier un film existant
     */
    public boolean modifierFilm(String id, String titre, String realisateur,
                                int duree, String genre, String description) {
        Film film = getFilmParId(id);

        if (film == null) {
            return false;
        }

        // Validation
        if (titre == null || titre.trim().isEmpty() ||
                realisateur == null || realisateur.trim().isEmpty() ||
                duree <= 0 || genre == null || genre.trim().isEmpty()) {
            return false;
        }

        // Mettre à jour les informations
        film.setTitre(titre.trim());
        film.setRealisateur(realisateur.trim());
        film.setDuree(duree);
        film.setGenre(genre.trim());
        film.setDescription(description != null ? description.trim() : "");

        return true;
    }

    /**
     * Supprimer un film par son ID
     */
    public boolean supprimerFilm(String id) {
        Film film = getFilmParId(id);

        if (film != null) {
            films.remove(film);
            return true;
        }

        return false;
    }

    // === MÉTHODES DE RECHERCHE ET FILTRAGE ===

    /**
     * Récupérer tous les films
     */
    public List<Film> getTousLesFilms() {
        return new ArrayList<>(films); // Retourne une copie
    }

    /**
     * Rechercher des films par titre (recherche partielle, insensible à la casse)
     */
    public List<Film> rechercherParTitre(String recherche) {
        if (recherche == null || recherche.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String rechercheLower = recherche.toLowerCase().trim();

        return films.stream()
                .filter(film -> film.getTitre().toLowerCase().contains(rechercheLower))
                .collect(Collectors.toList());
    }

    /**
     * Rechercher des films par réalisateur
     */
    public List<Film> rechercherParRealisateur(String realisateur) {
        if (realisateur == null || realisateur.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String realisateurLower = realisateur.toLowerCase().trim();

        return films.stream()
                .filter(film -> film.getRealisateur().toLowerCase().contains(realisateurLower))
                .collect(Collectors.toList());
    }

    /**
     * Rechercher des films par genre
     */
    public List<Film> rechercherParGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String genreLower = genre.toLowerCase().trim();

        return films.stream()
                .filter(film -> film.getGenre().toLowerCase().contains(genreLower))
                .collect(Collectors.toList());
    }

    /**
     * Recherche avancée avec plusieurs critères
     */
    public List<Film> rechercherAvancee(String titre, String realisateur, String genre, Integer dureeMax) {
        return films.stream()
                .filter(film -> {
                    boolean correspond = true;

                    if (titre != null && !titre.trim().isEmpty()) {
                        correspond = correspond && film.getTitre().toLowerCase().contains(titre.toLowerCase());
                    }

                    if (realisateur != null && !realisateur.trim().isEmpty()) {
                        correspond = correspond && film.getRealisateur().toLowerCase().contains(realisateur.toLowerCase());
                    }

                    if (genre != null && !genre.trim().isEmpty()) {
                        correspond = correspond && film.getGenre().toLowerCase().contains(genre.toLowerCase());
                    }

                    if (dureeMax != null && dureeMax > 0) {
                        correspond = correspond && film.getDuree() <= dureeMax;
                    }

                    return correspond;
                })
                .collect(Collectors.toList());
    }

    /**
     * Obtenir les films les plus récents (ajoutés en dernier)
     */
    public List<Film> getFilmsRecents(int nombre) {
        if (nombre <= 0 || nombre > films.size()) {
            nombre = Math.min(5, films.size());
        }

        int fromIndex = Math.max(0, films.size() - nombre);
        return new ArrayList<>(films.subList(fromIndex, films.size()));
    }

    // === MÉTHODES UTILITAIRES ===

    /**
     * Vérifier si un film existe déjà
     */
    public boolean filmExiste(String titre, String realisateur) {
        if (titre == null || realisateur == null) {
            return false;
        }

        return films.stream()
                .anyMatch(film -> film.getTitre().equalsIgnoreCase(titre.trim()) &&
                        film.getRealisateur().equalsIgnoreCase(realisateur.trim()));
    }

    /**
     * Vérifier si un film existe par ID
     */
    public boolean filmExisteParId(String id) {
        return getFilmParId(id) != null;
    }

    /**
     * Obtenir le nombre total de films
     */
    public int getNombreFilms() {
        return films.size();
    }

    /**
     * Obtenir la durée moyenne des films
     */
    public double getDureeMoyenne() {
        if (films.isEmpty()) {
            return 0;
        }

        double total = films.stream()
                .mapToInt(Film::getDuree)
                .sum();

        return total / films.size();
    }

    /**
     * Obtenir tous les genres disponibles (sans doublons)
     */
    public List<String> getGenresDisponibles() {
        return films.stream()
                .map(Film::getGenre)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Obtenir tous les réalisateurs (sans doublons)
     */
    public List<String> getRealisateurs() {
        return films.stream()
                .map(Film::getRealisateur)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Exporter les films sous forme de texte formaté
     */
    public String exporterFilms() {
        if (films.isEmpty()) {
            return "Aucun film dans la base de données.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== LISTE DES FILMS ===\n");
        sb.append("Total: ").append(films.size()).append(" films\n\n");

        for (int i = 0; i < films.size(); i++) {
            Film film = films.get(i);
            sb.append(String.format("%d. [ID: %s] %s\n", i + 1, film.getId(), film.toString()));
            sb.append(String.format("   Genre: %s | Durée: %d min\n", film.getGenre(), film.getDuree()));
            sb.append(String.format("   Description: %s\n\n",
                    film.getDescription().length() > 100 ?
                            film.getDescription().substring(0, 100) + "..." :
                            film.getDescription()));
        }

        return sb.toString();
    }

    /**
     * Vider la liste des films
     */
    public void viderFilms() {
        films.clear();
        dernierId = 0;
    }

    // === MÉTHODES PRIVÉES ===

    /**
     * Générer un ID unique pour un film
     */
    private String genererId() {
        dernierId++;
        return "FILM" + String.format("%04d", dernierId);
    }

    /**
     * Initialiser avec quelques films d'exemple
     */
    private void initialiserFilmsExemple() {
        ajouterFilm("Inception", "Christopher Nolan", 148, "Sci-Fi",
                "Un voleur qui s'infiltre dans les rêves pour implanter une idée.");
        ajouterFilm("Le Parrain", "Francis Ford Coppola", 175, "Drame",
                "La saga de la famille Corleone dans le monde de la mafia.");
        ajouterFilm("Pulp Fiction", "Quentin Tarantino", 154, "Crime",
                "Histoires entrelacées de criminels à Los Angeles.");
        ajouterFilm("Forrest Gump", "Robert Zemeckis", 142, "Drame",
                "L'histoire d'un homme simple qui vit des événements historiques.");
        ajouterFilm("The Dark Knight", "Christopher Nolan", 152, "Action",
                "Batman affronte le Joker à Gotham City.");
    }

    // === MÉTHODES STATIQUES POUR LE TEST ===

    public static void main(String[] args) {
        ControleurFilm controleur = new ControleurFilm();

        // Test des fonctionnalités
        System.out.println("=== TEST CONTRÔLEUR FILM ===\n");

        // 1. Afficher tous les films
        System.out.println("1. Tous les films:");
        controleur.getTousLesFilms().forEach(film ->
                System.out.println("   - " + film));

        // 2. Rechercher par titre
        System.out.println("\n2. Recherche 'Dark':");
        controleur.rechercherParTitre("Dark").forEach(film ->
                System.out.println("   - " + film));

        // 3. Ajouter un nouveau film
        System.out.println("\n3. Ajout d'un nouveau film:");
        boolean ajoute = controleur.ajouterFilm("Interstellar", "Christopher Nolan", 169, "Sci-Fi",
                "Un voyage spatial pour sauver l'humanité.");
        System.out.println("   Film ajouté: " + ajoute);

        // 4. Nombre de films
        System.out.println("\n4. Statistiques:");
        System.out.println("   Nombre de films: " + controleur.getNombreFilms());
        System.out.println("   Durée moyenne: " + controleur.getDureeMoyenne() + " min");

        // 5. Genres disponibles
        System.out.println("\n5. Genres disponibles:");
        controleur.getGenresDisponibles().forEach(genre ->
                System.out.println("   - " + genre));

        // 6. Export des films
        System.out.println("\n6. Export des films:");
        System.out.println(controleur.exporterFilms());
    }

    public void afficherFilms() {
    }

    public void rechercherEtAfficherFilms(String recherche) {
    }

    public void afficherStatistiques() {

    }
}