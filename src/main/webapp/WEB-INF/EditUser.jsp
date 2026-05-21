<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Modifier utilisateur</title>
		<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
	</head>
	
	<body>
	
		<%@ include file="includes/header.jsp" %>
		
		<h1>Modifier un utilisateur</h1>
	
		<form action="edit" method="post">
		
		    <!-- Champ caché pour l'ID -->
		    <input type="hidden" name="id" value="${utilisateur.id}">
		
		    Prénom : 
		    <input type="text" name="prenom" value="${utilisateur.prenom}">
		    <br><br>
		
		    Nom :
		    <input type="text" name="nom" value="${utilisateur.nom}">
		    <br><br>
		
		    Login :
		    <input type="text" name="login" value="${utilisateur.login}">
		    <br><br>
		
		    Password :
		    <input type="password" name="password" value="${utilisateur.password}">
		    <br><br>
		
		    <input type="submit" value="Enregistrer">
		
		</form>
	
	</body>
</html>
