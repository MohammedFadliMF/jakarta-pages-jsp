<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.domain.Country" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter une Ville</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #333; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], select { 
            width: 300px; padding: 8px; border: 1px solid #ddd; 
            border-radius: 4px; 
        }
        .btn { padding: 10px 20px; margin-right: 10px; border: none; 
               border-radius: 4px; cursor: pointer; }
        .btn-primary { background-color: #4CAF50; color: white; }
        .btn-secondary { background-color: #888; color: white; 
                         text-decoration: none; display: inline-block; }
    </style>
</head>
<body>
    <h1>Ajouter une Ville</h1>
    
    <form action="controller" method="post">
        <input type="hidden" name="action" value="addCity">
        
        <div class="form-group">
            <label for="city">Nom de la ville :</label>
            <input type="text" id="city" name="city" required>
        </div>
        
        <div class="form-group">
            <label for="countryId">Pays :</label>
            <select id="countryId" name="countryId" required>
                <option value="">-- Sélectionnez un pays --</option>
                <% 
                    List<Country> countries = (List<Country>) request.getAttribute("countries");
                    if (countries != null) {
                        for (Country country : countries) {
                %>
                <option value="<%= country.country_id() %>"><%= country.country() %></option>
                <% 
                        }
                    }
                %>
            </select>
        </div>
        
        <button type="submit" class="btn btn-primary">Ajouter</button>
        <a href="controller?action=listCities" class="btn btn-secondary">Annuler</a>
    </form>
</body>
</html>