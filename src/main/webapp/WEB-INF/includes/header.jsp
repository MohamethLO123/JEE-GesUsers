<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="beans.Utilisateur" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
	</head>
	<body>

		<div class="header">
		    <a href="<%= request.getContextPath() %>/list">Liste des utilisateurs</a>
		    <a href="<%= request.getContextPath() %>/add">Ajouter un utilisateur</a>
		    <% Utilisateur connecte = (Utilisateur) session.getAttribute("utilisateurConnecte"); %>
		    <% if (connecte != null) { %>
		        <span style="color:white; margin: 0 20px;">Bonjour, <%= connecte.getPrenom() %></span>
		        <a href="<%= request.getContextPath() %>/logout">Déconnexion</a>
		    <% } %>
		</div>

	</body>
</html>
