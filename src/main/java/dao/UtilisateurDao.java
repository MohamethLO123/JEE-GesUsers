package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import beans.Utilisateur;

public class UtilisateurDao 
{

    private static final ArrayList<Utilisateur> utilisateurs = new ArrayList<>();

    public static ArrayList<Utilisateur> lister() 
    {
        return utilisateurs;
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


    public static void supprimer(int id) 
    {
        utilisateurs.removeIf(u -> u.getId() == id);
    }

    public static void modifier(Utilisateur updatedUser) 
    {
        for (int i = 0; i < utilisateurs.size(); i++) 
        {
            if (utilisateurs.get(i).getId() == updatedUser.getId()) 
            {
                utilisateurs.set(i, updatedUser);
                break;
            }
        }
    }

}

