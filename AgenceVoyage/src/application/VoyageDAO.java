package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Voyage;
import model.Destination;

public class VoyageDAO {

    // Ajouter un voyage
    public void ajouterVoyage(Voyage v) {

        String sql = "INSERT INTO Voyage "
                   + "(idDestination, prix, nombrePlace) "
                   + "VALUES (?, ?, ?)";

        try {
            Connection con = ConnexionDB.connecter();

            if (con == null) {
                System.out.println("Connexion impossible !");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                sql,
                PreparedStatement.RETURN_GENERATED_KEYS
            );

            ps.setInt(1, v.getDestination().getIdDestination());
            ps.setDouble(2, v.getPrix());
            ps.setInt(3, v.getNombrePlace());

            int resultat = ps.executeUpdate();

            if (resultat > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    int id = rs.getInt(1);

                    v.setNumeroVoyage(id);

                    System.out.println(
                        "Voyage ajoute avec succes ! ID = " + id
                    );
                }

                rs.close();

            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(
                "Erreur lors de l'ajout du voyage : "
                + e.getMessage()
            );
        }
    }


    // Modifier le nombre de places
    public void modifierNombrePlace(Voyage v) {

        String sql = "UPDATE Voyage SET nombrePlace = ? "
                   + "WHERE numeroVoyage = ?";

        try {
            Connection con = ConnexionDB.connecter();

            if (con == null) {
                System.out.println("Connexion impossible !");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, v.getNombrePlace());
            ps.setInt(2, v.getNumeroVoyage());

            int resultat = ps.executeUpdate();

            if (resultat > 0) {
                System.out.println(
                    "Nombre de places mis a jour !"
                );
            } else {
                System.out.println("Voyage introuvable !");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(
                "Erreur lors de la modification : "
                + e.getMessage()
            );
        }
    }


    // Recuperer tous les voyages
    public ArrayList<Voyage> getAllVoyages() {

        ArrayList<Voyage> liste = new ArrayList<>();

        String sql = "SELECT v.numeroVoyage, v.prix, v.nombrePlace, "
                   + "d.idDestination, d.ville, d.pays, d.description "
                   + "FROM Voyage v "
                   + "JOIN Destination d "
                   + "ON v.idDestination = d.idDestination";

        try {
            Connection con = ConnexionDB.connecter();

            if (con == null) {
                System.out.println("Connexion impossible !");
                return liste;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Destination d = new Destination(
                    rs.getString("ville"),
                    rs.getString("pays"),
                    rs.getString("description")
                );

                d.setIdDestination(
                    rs.getInt("idDestination")
                );

                Voyage v = new Voyage(
                    rs.getInt("numeroVoyage"),
                    d,
                    rs.getDouble("prix"),
                    rs.getInt("nombrePlace")
                );

                liste.add(v);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(
                "Erreur lors de la recuperation : "
                + e.getMessage()
            );
        }

        return liste;
    }
}