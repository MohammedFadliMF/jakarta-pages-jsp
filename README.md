# Application Web JSP avec Architecture MVC

Application web Java EE utilisant JSP, Servlets et JDBC pour gérer les pays et villes de la base de données MySQL Sakila. Architecture MVC (Modèle-Vue-Contrôleur) pour une séparation claire des responsabilités.

## Architecture

```
Projet/src/main/
├── java/
│   ├── com.dao/
│   │   ├── DB.java                 (Connexion à la base)
│   │   ├── CityDAO.java            (CRUD Villes)
│   │   └── CountryDAO.java         (CRUD Pays)
│   ├── com.domain/
│   │   ├── City.java               (Record City)
│   │   └── Country.java            (Record Country)
│   └── com.web/
│       └── MyServlet.java          (Contrôleur principal)
├── webapp/
│   ├── listCountries.jsp           (Liste des pays)
│   ├── addCountry.jsp              (Ajout pays)
│   ├── editCountry.jsp             (Modification pays)
│   ├── listCities.jsp              (Liste des villes)
│   ├── addCity.jsp                 (Ajout ville)
│   ├── editCity.jsp                (Modification ville)
│   └── WEB-INF/
│       └── lib/
│           └── mysql-connector-j-*.jar
```

## Fonctionnalités

### Gestion des Pays (Countries)

| Action | URL | Méthode |
|--------|-----|---------|
| Liste des pays | `controller?action=listCountries` | GET |
| Ajouter un pays | `controller?action=showAddCountry` | GET |
| Sauvegarder | `controller?action=addCountry` | POST |
| Modifier | `controller?action=showEditCountry&id=X` | GET |
| Mettre à jour | `controller?action=editCountry` | POST |
| Supprimer | `controller?action=deleteCountry&id=X` | GET |

### Gestion des Villes (Cities)

| Action | URL | Méthode |
|--------|-----|---------|
| Liste des villes | `controller?action=listCities` | GET |
| Ajouter une ville | `controller?action=showAddCity` | GET |
| Sauvegarder | `controller?action=addCity` | POST |
| Modifier | `controller?action=showEditCity&id=X` | GET |
| Mettre à jour | `controller?action=editCity` | POST |
| Supprimer | `controller?action=deleteCity&id=X` | GET |

## Concepts Clés

### 1. Pattern Front Controller
Une **seule servlet** gère toutes les requêtes via le paramètre `action` :
```java
@WebServlet("/controller") // Point d'entrée unique
```

### 2. RequestDispatcher
Transfère le contrôle vers une JSP en conservant la requête :
```java
request.getRequestDispatcher("/page.jsp").forward(request, response);
```

### 3. Scope des Attributs
```java
// Request Scope - Données pour UNE requête
request.setAttribute("countries", countries);

// Application Scope - Données partagées (connexion DB)
getServletContext().setAttribute("dbConnection", connection);
```

### 4. Prepared Statements
PreparedStatement: est une interface de l'API JDBC qui permet d'exécuter des requêtes SQL paramétrées de manière sécurisée.
```java
PreparedStatement pstmt = connection.prepareStatement(
    "SELECT * FROM city WHERE city_id = ?"
);
pstmt.setInt(1, id);
```

### 5. Records Java
Classes immuables pour les données :
```java
public record Country(int countryId, String country, Timestamp lastUpdate) { }
// Génère automatiquement : constructeur, getters, equals, hashCode, toString
```
