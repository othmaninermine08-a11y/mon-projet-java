package application;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnexionDB {

    public static Connection connecter() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mariadb://127.0.0.1:3306/agence_voyage_db",
                "root",
                ""
            );

            System.out.println("Connexion réussie !");
            return con;

        } catch (Exception e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
            return null;
        }
    }
}
