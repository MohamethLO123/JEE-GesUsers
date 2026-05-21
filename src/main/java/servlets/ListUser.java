package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import dao.UtilisateurDao;


@WebServlet("/list")
public class ListUser extends HttpServlet 
{
    private static final long serialVersionUID = 1L;
    private static final String LIST_USERS = "/WEB-INF/ListUsers.jsp";

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException 
    {

        request.setAttribute("utilisateurs", UtilisateurDao.lister());
        getServletContext().getRequestDispatcher(LIST_USERS).forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException 
    {
        doGet(request, response);
    }
}

