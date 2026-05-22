package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import beans.Utilisateur;

public class UtilisateurDao
{

    public static Utilisateur authentifier(String login, String password)
    {
        String sql = "SELECT id, prenom, nom, login, password FROM utilisateur WHERE login = ? AND password = ?";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, login);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("prenom"),
                        rs.getString("nom"),
                        rs.getString("login"),
                        rs.getString("password")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'authentification !");
            e.printStackTrace();
        }

        return null;
    }

    public static ArrayList<Utilisateur> lister()
    {
        ArrayList<Utilisateur> utilisateurs = new ArrayList<>();
        String sql = "SELECT id, prenom, nom, login, password FROM utilisateur";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                utilisateurs.add(new Utilisateur(
                    rs.getInt("id"),
                    rs.getString("prenom"),
                    rs.getString("nom"),
                    rs.getString("login"),
                    rs.getString("password")
                ));
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération des utilisateurs !");
            e.printStackTrace();
        }

        return utilisateurs;
    }

    public static Utilisateur getById(int id)
    {
        String sql = "SELECT id, prenom, nom, login, password FROM utilisateur WHERE id = ?";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("prenom"),
                        rs.getString("nom"),
                        rs.getString("login"),
                        rs.getString("password")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération de l'utilisateur !");
            e.printStackTrace();
        }

        return null;
    }

    public static boolean ajouter(Utilisateur u) {

        String sql = "INSERT INTO utilisateur (id, prenom, nom, login, password) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.println("🔵 Tentative d'insertion dans la base...");

            ps.setInt(1, u.getId());
            ps.setString(2, u.getPrenom());
            ps.setString(3, u.getNom());
            ps.setString(4, u.getLogin());
            ps.setString(5, u.getPassword());

            ps.executeUpdate();

            System.out.println("✅ Utilisateur ajouté avec succès !");
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'insertion !");
            e.printStackTrace();
            return false;
        }
    }


    public static boolean supprimer(int id)
    {
        String sql = "DELETE FROM utilisateur WHERE id = ?";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la suppression !");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean modifier(Utilisateur updatedUser)
    {
        String sql = "UPDATE utilisateur SET prenom=?, nom=?, login=?, password=? WHERE id=?";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, updatedUser.getPrenom());
            ps.setString(2, updatedUser.getNom());
            ps.setString(3, updatedUser.getLogin());
            ps.setString(4, updatedUser.getPassword());
            ps.setInt(5, updatedUser.getId());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la modification !");
            e.printStackTrace();
            return false;
        }
    }

}

