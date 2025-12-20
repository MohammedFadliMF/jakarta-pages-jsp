<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.domain.Country" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Pays</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #333; }
        table { border-collapse: collapse; width: 100%; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        tr:hover { background-color: #f5f5f5; }
        .btn { padding: 8px 16px; margin: 2px; text-decoration: none; 
               border-radius: 4px; display: inline-block; }
        .btn-primary { background-color: #4CAF50; color: white; }
        .btn-edit { background-color: #2196F3; color: white; }
        .btn-delete { background-color: #f44336; color: white; }
        .nav { margin-bottom: 20px; }
    </style>
</head>
<body>
    <div class="nav">
        <a href="controller?action=listCountries" class="btn btn-primary">Pays</a>
        <a href="controller?action=listCities" class="btn btn-primary">Villes</a>
    </div>
    
    <h1>Liste des Pays</h1>
    
    <a href="controller?action=showAddCountry" class="btn btn-primary">+ Ajouter un pays</a>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Pays</th>
                <th>Dernière mise à jour</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <% 
                List<Country> countries = (List<Country>) request.getAttribute("countries");
                if (countries != null) {
                    for (Country country : countries) {
            %>
            <tr>
                <td><%= country.country_id() %></td>
                <td><%= country.country() %></td>
                <td><%= country.lastUpdate() %></td>
                <td>
                    <a href="controller?action=showEditCountry&id=<%= country.country_id() %>" 
                       class="btn btn-edit">Modifier</a>
                    <a href="controller?action=deleteCountry&id=<%= country.country_id() %>" 
                       class="btn btn-delete" 
                       onclick="return confirm('Êtes-vous sûr de vouloir supprimer ce pays ?')">
                       Supprimer</a>
                </td>
            </tr>
            <% 
                    }
                }
            %>
        </tbody>
    </table>
</body>
</html>