package com.cinema.Observateur;

import com.cinema.Modele.Reservation;

/**
 * BookingObserver - Interface pour les observateurs de réservation
 */
public interface BookingObserver {
    void update(Reservation reservation, String eventType);
    String getObserverName();
    String getObserverType();
}