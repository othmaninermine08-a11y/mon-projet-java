package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Reservation;

public class ReservationDAO {

    public void ajouterReservation(Reservation r) {

        String sql = "INSERT INTO reservation (numeroClient, numeroVoyage, nombrePersonnes) VALUES (?, ?, ?)";

        try {
            Connection con = ConnexionDB.connecter();

            PreparedStatement ps = con.prepareStatement(
                sql,
                PreparedStatement.RETURN_GENERATED_KEYS
            );

            ps.setInt(1, r.getClient().getNum());
            ps.setInt(2, r.getVoyage().getNumeroVoyage());
            ps.setInt(3, r.getnombrePersonnes());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                int id = rs.getInt(1);

                r.setNumeroReservation(id);

                System.out.println("Réservation ajoutée ! ID = " + id);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}