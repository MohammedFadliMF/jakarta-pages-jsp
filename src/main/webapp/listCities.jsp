<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, java.util.Map, java.util.stream.Collectors" %>
<%@ page import="com.domain.City, com.domain.Country" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Villes</title>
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
    
    <h1>Liste des Villes</h1>
    
    <a href="controller?action=showAddCity" class="btn btn-primary">+ Ajouter une ville</a>
    
    <% 
        List<City> cities = (List<City>) request.getAttribute("cities");
        List<Country> countries = (List<Country>) request.getAttribute("countries");
        
        // Créer une map pour accéder facilement aux noms de pays
        Map<Integer, String> countryMap = countries.stream()
            .collect(Collectors.toMap(Country::country_id, Country::country));
    %>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Ville</th>
                <th>Pays</th>
                <th>Dernière mise à jour</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <% 
                if (cities != null) {
                    for (City city : cities) {
                        String countryName = countryMap.get(city.country_id());
            %>
            <tr>
                <td><%= city.city_id() %></td>
                <td><%= city.city() %></td>
                <td><%= countryName != null ? countryName : "N/A" %></td>
                <td><%= city.lastUpdate() %></td>
                <td>
                    <a href="controller?action=showEditCity&id=<%= city.city_id() %>" 
                       class="btn btn-edit">Modifier</a>
                    <a href="controller?action=deleteCity&id=<%= city.city_id() %>" 
                       class="btn btn-delete" 
                       onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette ville ?')">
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