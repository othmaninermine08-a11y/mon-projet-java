package model;

public class Reservation implements Affichable {

    // Attributs
    private int numeroReservation;
    private Client client;
    private Voyage voyage;
    private int nombrePersonnes;

    // Constructeur
    public Reservation(int numeroReservation, Client client,
                       Voyage voyage, int nombrePersonnes) {

        this.numeroReservation = numeroReservation;
        this.client = client;
        this.voyage = voyage;
        this.nombrePersonnes = nombrePersonnes;
    }

    // Getters
    public int getNumeroReservation() {
        return numeroReservation;
    }

    public Client getClient() {
        return client;
    }

    public Voyage getVoyage() {
        return voyage;
    }

    public int getnombrePersonnes() {
        return nombrePersonnes;
    }

    // Setters
    public void setNumeroReservation(int numeroReservation) {
        this.numeroReservation = numeroReservation;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void setVoyage(Voyage voyage) {
        this.voyage = voyage;
    }

    public void setnombrePersonnes(int nombrePersonnes) {
        this.nombrePersonnes = nombrePersonnes;
    }

    // Calcul du prix total
    public double calculerPrixTotal() {
        return voyage.getPrix() * nombrePersonnes;
    }

    // Méthode d'affichage
    public void afficherReservation() {

        System.out.println("Numéro réservation : " + numeroReservation);

        System.out.println("Informations du client :");
        System.out.println("Nom : " + client.getNom());
        System.out.println("Prénom : " + client.getPrenom());
        System.out.println("Email : " + client.getMail());
        System.out.println("Numéro client : " + client.getNum());

        System.out.println("Informations du voyage :");
        voyage.afficherVoyage();

        System.out.println("Nombre de personnes : " + nombrePersonnes);

        System.out.println("Prix total : " + calculerPrixTotal() + " DT");
    }
    @Override
    public void afficher() {
        afficherReservation();
    }
}