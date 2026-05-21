package forms;

import java.util.HashMap;
import java.util.Map;

import beans.Utilisateur;
import dao.UtilisateurDao;
import jakarta.servlet.http.HttpServletRequest;

public class AddUserForm 
{

    private static final String ID = "id";
    private static final String NOM = "nom";
    private static final String PRENOM = "prenom";
    private static final String LOGIN = "login";
    private static final String PASSWORD = "password";

    private Utilisateur utilisateur;
    private HttpServletRequest request;
    private Map<String, String> erreurs;
    private boolean status;
    private String statusMessage;

    public AddUserForm(HttpServletRequest request) 
    {
        this.request = request;
        this.erreurs = new HashMap<>();
        this.status = false;
    }

    public boolean ajouter() 
    {

        String idStr = getParameter(ID);
        String nom = getParameter(NOM);
        String prenom = getParameter(PRENOM);
        String login = getParameter(LOGIN);
        String password = getParameter(PASSWORD);

        validerChamps(ID, NOM, PRENOM, LOGIN, PASSWORD);

        if (erreurs.isEmpty()) 
        {
            int id = Integer.parseInt(idStr);
            utilisateur = new Utilisateur(id, prenom, nom, login, password);

            UtilisateurDao.ajouter(utilisateur);
            status = true;

            if (status) 
            {
                statusMessage = "Ajout effectué avec succès";
            } else 
            {
                statusMessage = "Échec de l'ajout";
            }
        } 
        
        else 
        {
            statusMessage = "Champs invalides";
        }

        return status;
    }

    private String getParameter(String name) 
    {
        String value = request.getParameter(name);
        if (value == null || value.trim().isEmpty()) 
        {
            return null;
        }
        return value.trim();
    }

    private void validerChamps(String... champs) 
    {
        for (String champ : champs) {
            if (getParameter(champ) == null) 
            {
                erreurs.put(champ, "Ce champ est obligatoire");
            }
        }
    }

    public Map<String, String> getErreurs() {
        return erreurs;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }
}
