package com.cinema;

/**
 * BookingSubject - Interface pour les sujets observables
 */
public interface BookingSubject {
    void registerObserver(BookingObserver observer);
    void removeObserver(BookingObserver observer);
    void notifyObservers(Reservation reservation, String eventType);
}