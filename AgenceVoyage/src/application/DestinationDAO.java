package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Destination;

public class DestinationDAO {

    public void ajouterDestination(Destination d) {

        String sql = "INSERT INTO destination (ville, pays, description) VALUES (?, ?, ?)";

        try {
            Connection con = ConnexionDB.connecter();

            PreparedStatement ps = con.prepareStatement(
                sql,
                PreparedStatement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, d.getVille());
            ps.setString(2, d.getPays());
            ps.setString(3, d.getDescription());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                int id = rs.getInt(1);
                d.setIdDestination(id);

                System.out.println("Destination ajoutée ! ID = " + id);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
