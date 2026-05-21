package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import beans.Utilisateur;
import dao.UtilisateurDao;


@WebServlet("/edit")
public class EditUser extends HttpServlet 
{
    private static final long serialVersionUID = 1L;
    private static final String EDIT_PAGE = "/WEB-INF/EditUser.jsp";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {

        int id = Integer.parseInt(request.getParameter("id"));
        Utilisateur utilisateur = UtilisateurDao.getById(id);

        request.setAttribute("utilisateur", utilisateur);
        getServletContext().getRequestDispatcher(EDIT_PAGE).forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {

        int id = Integer.parseInt(request.getParameter("id"));
        String prenom = request.getParameter("prenom");
        String nom = request.getParameter("nom");
        String login = request.getParameter("login");
        String password = request.getParameter("password");

        Utilisateur updated = new Utilisateur(id, prenom, nom, login, password);
        UtilisateurDao.modifier(updated);

        response.sendRedirect("list");
    }
}
