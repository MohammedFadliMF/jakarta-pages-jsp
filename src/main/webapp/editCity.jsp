<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.domain.City, com.domain.Country" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier une Ville</title>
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
        .btn-primary { background-color: #2196F3; color: white; }
        .btn-secondary { background-color: #888; color: white; 
                         text-decoration: none; display: inline-block; }
    </style>
</head>
<body>
    <% 
        City city = (City) request.getAttribute("city");
        List<Country> countries = (List<Country>) request.getAttribute("countries");
    %>
    
    <h1>Modifier une Ville</h1>
    
    <form action="controller" method="post">
        <input type="hidden" name="action" value="editCity">
        <input type="hidden" name="id" value="<%= city.city_id() %>">
        
        <div class="form-group">
            <label for="city">Nom de la ville :</label>
            <input type="text" id="city" name="city" 
                   value="<%= city.city() %>" required>
        </div>
        
        <div class="form-group">
            <label for="countryId">Pays :</label>
            <select id="countryId" name="countryId" required>
                <% 
                    if (countries != null) {
                        for (Country country : countries) {
                            boolean selected = (country.country_id() == city.country_id());
                %>
                <option value="<%= country.country_id() %>" 
                        <%= selected ? "selected" : "" %>>
                    <%= country.country() %>
                </option>
                <% 
                        }
                    }
                %>
            </select>
        </div>
        
        <button type="submit" class="btn btn-primary">Modifier</button>
        <a href="controller?action=listCities" class="btn btn-secondary">Annuler</a>
    </form>
</body>
</html>