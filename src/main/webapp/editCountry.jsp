<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.domain.Country" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier un Pays</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #333; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"] { width: 300px; padding: 8px; border: 1px solid #ddd; 
                             border-radius: 4px; }
        .btn { padding: 10px 20px; margin-right: 10px; border: none; 
               border-radius: 4px; cursor: pointer; }
        .btn-primary { background-color: #2196F3; color: white; }
        .btn-secondary { background-color: #888; color: white; 
                         text-decoration: none; display: inline-block; }
    </style>
</head>
<body>
    <% 
        Country country = (Country) request.getAttribute("country");
    %>
    
    <h1>Modifier un Pays</h1>
    
    <form action="controller" method="post">
        <input type="hidden" name="action" value="editCountry">
        <input type="hidden" name="id" value="<%= country.country_id() %>">
        
        <div class="form-group">
            <label for="country">Nom du pays :</label>
            <input type="text" id="country" name="country" 
                   value="<%= country.country() %>" required>
        </div>
        
        <button type="submit" class="btn btn-primary">Modifier</button>
        <a href="controller?action=listCountries" class="btn btn-secondary">Annuler</a>
    </form>
</body>
</html>