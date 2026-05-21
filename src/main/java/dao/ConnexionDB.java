package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionDB {

    private static final String URL =
            "jdbc:mysql://localhost:3306/gesusers4?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connexion à la base de données réussie !");
            return conn;

        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver MySQL introuvable ! Vérifiez que mysql-connector-j.jar est dans WEB-INF/lib/");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.out.println("❌ Erreur de connexion à la base de données !");
            e.printStackTrace();
            return null;
        }
    }
}
