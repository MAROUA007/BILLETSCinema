package com.cinema;

import com.cinema.Reservation;

/**
 * BookingObserver - Interface pour les observateurs de réservation
 */
public interface BookingObserver {
    void update(Reservation reservation, String eventType);
    String getObserverName();
    String getObserverType();
}