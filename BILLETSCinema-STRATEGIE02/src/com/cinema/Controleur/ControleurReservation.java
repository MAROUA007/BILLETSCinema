package com.cinema.Controleur;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.cinema.Composition.SingleTicket;
import com.cinema.Composition.TicketComponent;
import com.cinema.Composition.TicketPackage;
import com.cinema.Modele.Reservation;
import com.cinema.Modele.Utilisateur;
import com.cinema.Observateur.BookingObserver;
import com.cinema.Observateur.BookingSubject;

public class ControleurReservation {
    private Map<String, Reservation> reservations = new HashMap<>();

    // Méthode 1 : Création avec ID spécifié
    public Reservation creerReservation(String reservationId, Utilisateur utilisateur,
                                        TicketComponent ticket, String dateReservation) {
        Reservation reservation = new Reservation(
                reservationId,
                utilisateur,
                ticket,
                dateReservation
        );
        reservations.put(reservationId, reservation);
        System.out.println(" Réservation créée: " + reservationId);
        return reservation;
    }

    // Méthode 2 : Création avec ID auto-généré (plus simple)
    public Reservation creerReservation(Utilisateur utilisateur, TicketComponent ticket) {
        String reservationId = "RES" + System.currentTimeMillis();
        Reservation reservation = new Reservation(
                reservationId,
                utilisateur,
                ticket,
                java.time.LocalDate.now().toString()  // Date actuelle
        );
        reservations.put(reservationId, reservation);
        System.out.println(" Réservation créée: " + reservationId);
        return reservation;
    }

    public Reservation creerReservationSimple(Utilisateur utilisateur,
                                              String nomEvenement,
                                              String place,
                                              double prix,
                                              String heure) {
        SingleTicket ticket = new SingleTicket(nomEvenement, place, prix, heure);
        return creerReservation(utilisateur, ticket);
    }

    public Reservation creerReservationForfait(Utilisateur utilisateur,
                                               String nomForfait,
                                               double reduction) {
        TicketPackage ticketPackage = new TicketPackage(nomForfait, reduction);
        return creerReservation(utilisateur, ticketPackage);
    }

    public void ajouterTicketAuForfait(String reservationId, TicketComponent ticket) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation != null &&
                reservation.getTicketComponent() instanceof TicketPackage) {
            TicketPackage ticketPackage = (TicketPackage) reservation.getTicketComponent();
            ticketPackage.addComponent(ticket);
            System.out.println("Ticket ajouté au forfait " + reservationId);
        } else {
            System.out.println(" Impossible d'ajouter au forfait");
        }
    }

    public void annulerReservation(String reservationId) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation != null) {
            reservation.setStatut("ANNULEE");  // CORRIGÉ : utilise setStatut() au lieu de annuler()
            System.out.println(" Réservation annulée: " + reservationId);
        }
    }

    public Reservation getReservation(String reservationId) {
        return reservations.get(reservationId);
    }

    public double calculerTotal(Reservation reservation) {
        return reservation.getPrixTotal();
    }


    public List<Reservation> getReservationsUtilisateur(Utilisateur utilisateur) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation reservation : reservations.values()) {
            if (reservation.getUtilisateur() != null &&
                    reservation.getUtilisateur().equals(utilisateur)) {
                result.add(reservation);
            }
        }
        return result;
    }

    // Méthode supplémentaire : afficher toutes les réservations
    public void afficherToutesReservations() {
        System.out.println("\n=== TOUTES LES RÉSERVATIONS ===");
        if (reservations.isEmpty()) {
            System.out.println("Aucune réservation.");
        } else {
            for (Reservation res : reservations.values()) {
                res.displayBookingDetails();
                System.out.println();
            }
        }
    }

   // nombre de réservations
    public int getNombreReservations() {
        return reservations.size();
    }


    /**
     * NotificationManager - Gère les observateurs et les notifications
     */
    public static class NotificationManager implements BookingSubject {

        private List<BookingObserver> observers;
        private static NotificationManager instance;

        public NotificationManager() {
            this.observers = new ArrayList<>();
        }

        public static NotificationManager getInstance() {
            if (instance == null) {
                instance = new NotificationManager();
            }
            return instance;
        }

        @Override
        public void registerObserver(BookingObserver observer) {
            observers.add(observer);
            System.out.println("Observateur enregistré: " + observer.getObserverName());
        }

        @Override
        public void removeObserver(BookingObserver observer) {
            observers.remove(observer);
            System.out.println(" Observateur retiré: " + observer.getObserverName());
        }

        @Override
        public void notifyObservers(Reservation reservation, String eventType) {
            System.out.println("\n NOTIFICATION: " + eventType + " - Réservation #" + reservation.getId());
            for (BookingObserver observer : observers) {
                observer.update(reservation, eventType);
            }
        }

        public void notifierCreation(Reservation reservation) {
            notifyObservers(reservation, "RESERVATION_CREEE");
        }

        public void notifierAnnulation(Reservation reservation) {
            notifyObservers(reservation, "RESERVATION_ANNULEE");
        }

        public void notifierModification(Reservation reservation) {
            notifyObservers(reservation, "RESERVATION_MODIFIEE");
        }

        public void notifierRappel(Reservation reservation) {
            notifyObservers(reservation, "RAPPEL_SEANCE");
        }

        public void notifierPaiement(Reservation reservation) {
            notifyObservers(reservation, "PAIEMENT_CONFIRME");
        }

        public void afficherObservateurs() {
            System.out.println("\n OBSERVATEURS ACTIFS (" + observers.size() + "):");
            for (BookingObserver obs : observers) {
                System.out.println("   • " + obs.getObserverName() + " (" + obs.getObserverType() + ")");
            }
        }
    }
}