<%@page import="java.util.ArrayList"%>
<%@page import="beans.Utilisateur"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<% ArrayList<Utilisateur> liste = (ArrayList<Utilisateur>) request.getAttribute("utilisateurs"); %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Liste des utilisateurs</title>
		<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
	</head>
	<body>
	
		<%@ include file="includes/header.jsp" %>
		
		<h1>Liste des utilisateurs</h1>
		
		<table border="1" cellpadding="5">
		    <tr>
		        <th>ID</th>
		        <th>Prénom</th>
		        <th>Nom</th>
		        <th>Login</th>
		        <th>Password</th>
		        <th>Action</th>
		    </tr>
		
			<%		
		    for (Utilisateur u : liste) {
			%>
		    <tr>
		        <td><%= u.getId() %></td>
		        <td><%= u.getPrenom() %></td>
		        <td><%= u.getNom() %></td>
		        <td><%= u.getLogin() %></td>
		        <td><%= u.getPassword() %></td>
		        <td>
		            <a href="edit?id=<%= u.getId() %>">Modifier</a> |
		            <a href="delete?id=<%= u.getId() %>">Supprimer</a>
		        </td>
		    </tr>
			<%
		    }
			%>
		
		</table>
	
	</body>
</html>
