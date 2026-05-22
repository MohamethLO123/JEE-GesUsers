package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

import beans.Utilisateur;
import dao.UtilisateurDao;

@WebServlet("/login")
public class Login extends HttpServlet
{
    private static final long serialVersionUID = 1L;
    private static final String LOGIN_PAGE = "/WEB-INF/Login.jsp";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("utilisateurConnecte") != null) {
            response.sendRedirect(request.getContextPath() + "/list");
            return;
        }
        getServletContext().getRequestDispatcher(LOGIN_PAGE).forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        String login = request.getParameter("login");
        String password = request.getParameter("password");

        Utilisateur utilisateur = UtilisateurDao.authentifier(login, password);

        if (utilisateur != null) {
            HttpSession session = request.getSession();
            session.setAttribute("utilisateurConnecte", utilisateur);
            response.sendRedirect(request.getContextPath() + "/list");
        } else {
            request.setAttribute("erreur", "Login ou mot de passe incorrect.");
            getServletContext().getRequestDispatcher(LOGIN_PAGE).forward(request, response);
        }
    }
}
