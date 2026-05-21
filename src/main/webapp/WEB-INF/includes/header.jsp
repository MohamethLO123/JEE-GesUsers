<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
		</div>
	
	</body>
</html>
