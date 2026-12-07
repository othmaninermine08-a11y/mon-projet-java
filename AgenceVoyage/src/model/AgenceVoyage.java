package model;

import java.util.ArrayList;

public class AgenceVoyage {

    // Attributs
    private String nomAgence;
    private ArrayList<Voyage> voyages;
    private ArrayList<Reservation> reservations;

    // Constructeur
    public AgenceVoyage(String nomAgence) {
        this.nomAgence = nomAgence;

        voyages = new ArrayList<Voyage>();
        reservations = new ArrayList<Reservation>();
    }

    // Getters
    public String getNomAgence() {
        return nomAgence;
    }

    public ArrayList<Voyage> getVoyages() {
        return voyages;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }

    // Setters
    public void setNomAgence(String nomAgence) {
        this.nomAgence = nomAgence;
    }

    public void setVoyages(ArrayList<Voyage> voyages) {
        this.voyages = voyages;
    }

    public void setReservations(ArrayList<Reservation> reservations) {
        this.reservations = reservations;
    }

    // Ajouter un voyage
    public void ajouterVoyage(Voyage v) {
        voyages.add(v);
    }

    // Ajouter une réservation
    public void ajouterReservation(Reservation r) {
        reservations.add(r);
    }

    // Afficher les voyages
    public void afficherVoyages() {
        System.out.println("===== LISTE DES VOYAGES =====");

        for (Voyage v : voyages) {
            v.afficherVoyage();
            System.out.println("--------------------");
        }
    }

    // Afficher les réservations
    public void afficherReservations() {
        System.out.println("===== LISTE DES RESERVATIONS =====");

        for (Reservation r : reservations) {
            r.afficherReservation();
            System.out.println("--------------------");
        }
    }
}