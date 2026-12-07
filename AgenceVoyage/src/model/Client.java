package model;

public class Client extends Personne {

    // Attribut
    private int numeroClient;

    // Constructeur
    public Client(String nom, String prenom, String mail, int numeroClient) {
        super(nom, prenom, mail);
        this.numeroClient = numeroClient;
    }

    // Getter
    public int getNum() {
        return numeroClient;
    }

    // Setter
    public void setNum(int numero) {
        this.numeroClient = numero;
    }
}
