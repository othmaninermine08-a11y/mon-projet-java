package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Client;

public class ClientDAO {

    public void ajouterClient(Client c) {

        String sql = "INSERT INTO client (nom, prenom, mail) VALUES (?, ?, ?)";

        try {
            Connection con = ConnexionDB.connecter();

            PreparedStatement ps = con.prepareStatement(
                sql,
                PreparedStatement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getMail());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                int id = rs.getInt(1);

                c.setNum(id);

                System.out.println("Client ajouté ! ID = " + id);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}