package com.cinema.Observateur;

import com.cinema.Modele.Reservation;

/**
 * BookingSubject - Interface pour les sujets observables
 */
public interface BookingSubject {
    void registerObserver(BookingObserver observer);
    void removeObserver(BookingObserver observer);
    void notifyObservers(Reservation reservation, String eventType);
}