package model;

public class Destination {

    // Attributs
    private String ville;
    private String pays;
    private String description;
    private int idDestination;

    // Constructeur
    public Destination(String ville, String pays, String description) {
        this.ville = ville;
        this.pays = pays;
        this.description = description;
    }

    // Getters
    public String getVille() {
        return ville;
    }

    public String getPays() {
        return pays;
    }

    public String getDescription() {
        return description;
    }
    public int getIdDestination() {
        return idDestination;
    }

   

    // Setters
    public void setVille(String ville) {
        this.ville = ville;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public void setDescription(String description) {
        this.description = description;
    } 
    public void setIdDestination(int idDestination) {
        this.idDestination = idDestination;
    }

    // Méthode d'affichage
    public void afficheDestination() {
        System.out.println("Ville : " + ville);
        System.out.println("Pays : " + pays);
        System.out.println("Description : " + description);
    }
}
