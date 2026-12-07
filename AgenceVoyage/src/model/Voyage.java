package model;

public class Voyage implements Affichable{

    // Attributs
    private int numeroVoyage;
    private Destination destination;
    private double prix;
    private int nombrePlace;

    // Constructeur
    public Voyage(int numeroVoyage, Destination destination, double prix, int nombrePlace) {
        this.numeroVoyage = numeroVoyage;
        this.destination = destination;
        this.prix = prix;
        this.nombrePlace = nombrePlace;
    }

    // Getters
    public int getNumeroVoyage() {
        return numeroVoyage;
    }

    public Destination getDestination() {
        return destination;
    }

    public double getPrix() {
        return prix;
    }

    public int getNombrePlace() {
        return nombrePlace;
    }

    // Setters
    public void setNumeroVoyage(int numeroVoyage) {
        this.numeroVoyage = numeroVoyage;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setNombrePlace(int nombrePlace) {
        this.nombrePlace = nombrePlace;
    }

    // Méthode d'affichage
    public void afficherVoyage() {
        System.out.println("Numéro voyage : " + numeroVoyage);

        if (destination != null) {
            destination.afficheDestination();
        }

        System.out.println("Prix : " + prix + " DT");
        System.out.println("Nombre de places disponibles : " + nombrePlace);
    }
    @Override
    public void afficher() {
        afficherVoyage();
    }
}