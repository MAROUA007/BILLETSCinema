package com.cinema.Vue;

import com.cinema.Modele.Film;

import java.util.List;

public class VueFilm {

    public void afficherFilms(List<Film> films) {
        System.out.println("\n LISTE DES FILMS DISPONIBLES");
        System.out.println("--------------------------------");

        if (films.isEmpty()) {
            System.out.println("Aucun film disponible.");
            return;
        }

        for (int i = 0; i < films.size(); i++) {
            Film film = films.get(i);
            System.out.println((i + 1) + ". " + film.getTitre()
                    + " | Durée: " + film.getDuree() + " min"
                    + " | Genre: " + film.getGenre());
        }
    }

    public void afficherFilmSelectionne(Film film) {
        System.out.println("\n Film sélectionné");
        System.out.println("Titre : " + film.getTitre());
        System.out.println("Durée : " + film.getDuree() + " min");
        System.out.println("Genre : " + film.getGenre());
    }
}