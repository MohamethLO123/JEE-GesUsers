<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
	<head>
	    <meta charset="UTF-8">
	    <title>Ajouter un utilisateur</title>
	    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
	</head>
	<body>
		
		<%@ include file="includes/header.jsp" %>
		
		<h1>Ajouter un utilisateur</h1>
		
		<form action="add" method="post">
			
			ID :
			<input type="number" name="id" value="${param.id}">
			<span style="color:red">${form.erreurs['id']}</span>
			<br><br>
			
			Prénom :
			<input type="text" name="prenom" value="${param.prenom}">
			<span style="color:red">${form.erreurs['prenom']}</span>
			<br><br>
			
			Nom :
			<input type="text" name="nom" value="${param.nom}">
			<span style="color:red">${form.erreurs['nom']}</span>
			<br><br>
			
			Login :
			<input type="text" name="login" value="${param.login}">
			<span style="color:red">${form.erreurs['login']}</span>
			<br><br>
			
			Password :
			<input type="password" name="password" value="${param.password}">
			<span style="color:red">${form.erreurs['password']}</span>
			<br><br>
			
			<input type="submit" value="Ajouter">
		
		</form>
		
		<p style="color:blue">${form.statusMessage}</p>
	
	</body>
</html>
