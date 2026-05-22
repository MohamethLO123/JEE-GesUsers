<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

    <h1>Connexion</h1>

    <% String erreur = (String) request.getAttribute("erreur"); %>
    <% if (erreur != null) { %>
        <p class="erreur"><%= erreur %></p>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/login">
        <label>Login :</label>
        <input type="text" name="login" required autofocus />

        <label>Mot de passe :</label>
        <input type="password" name="password" required />

        <input type="submit" value="Se connecter" />
    </form>

</body>
</html>
