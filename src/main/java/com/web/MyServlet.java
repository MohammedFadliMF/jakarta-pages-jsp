package com.web;

import com.dao.*;
import com.domain.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/controller/*")
public class MyServlet extends HttpServlet {
    
    private Connection connection;
    
    @Override
    public void init() throws ServletException {
        connection = DB.getConnection();
        getServletContext().setAttribute("dbConnection", connection);
       
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        try {
            if (action == null || action.equals("listCountries")) {
                listCountries(request, response);
            } else if (action.equals("listCities")) {
                listCities(request, response);
            } else if (action.equals("showAddCountry")) {
                showAddCountryForm(request, response);
            } else if (action.equals("showAddCity")) {
                showAddCityForm(request, response);
            } else if (action.equals("showEditCountry")) {
                showEditCountryForm(request, response);
            } else if (action.equals("showEditCity")) {
                showEditCityForm(request, response);
            } else if (action.equals("deleteCountry")) {
                deleteCountry(request, response);
            } else if (action.equals("deleteCity")) {
                deleteCity(request, response);
            } else {
                response.sendRedirect("controller?action=listCountries");
            }
        } catch (SQLException e) {
            throw new ServletException("Erreur lors de l'accès à la base de données", e);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        try {
            if (action.equals("addCountry")) {
                addCountry(request, response);
            } else if (action.equals("addCity")) {
                addCity(request, response);
            } else if (action.equals("editCountry")) {
                editCountry(request, response);
            } else if (action.equals("editCity")) {
                editCity(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException("Erreur lors de l'accès à la base de données", e);
        }
    }
        
    private void listCountries(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        CountryDAO dao = new CountryDAO(connection);
        List<Country> countries = dao.get();
        
        request.setAttribute("countries", countries);
        request.getRequestDispatcher("/listCountries.jsp").forward(request, response);
    }
    
    private void showAddCountryForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/addCountry.jsp").forward(request, response);
    }
    
    private void addCountry(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String countryName = request.getParameter("country");
        
        CountryDAO dao = new CountryDAO(connection);
        dao.add(countryName);
        
        response.sendRedirect("controller?action=listCountries");
    }
    
    private void showEditCountryForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        CountryDAO dao = new CountryDAO(connection);
        Country country = dao.get(id);
        
        request.setAttribute("country", country);
        request.getRequestDispatcher("/editCountry.jsp").forward(request, response);
    }
    
    private void editCountry(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String country = request.getParameter("country");
        
        CountryDAO dao = new CountryDAO(connection);
        dao.edit(id,country);
        
        response.sendRedirect("controller?action=listCountries");
    }
    
    private void deleteCountry(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        CountryDAO dao = new CountryDAO(connection);
        dao.delete(id);
        
        response.sendRedirect("controller?action=listCountries");
    }
    
    
    private void listCities(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        CityDAO cityDao = new CityDAO(connection);
        CountryDAO countryDao = new CountryDAO(connection);
        
        List<City> cities = cityDao.get();
        List<Country> countries = countryDao.get();
        
        request.setAttribute("cities", cities);
        request.setAttribute("countries", countries);
        request.getRequestDispatcher("/listCities.jsp").forward(request, response);
    }
    
    private void showAddCityForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        CountryDAO dao = new CountryDAO(connection);
        List<Country> countries = dao.get();
        
        request.setAttribute("countries", countries);
        request.getRequestDispatcher("/addCity.jsp").forward(request, response);
    }
    
    private void addCity(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String city = request.getParameter("city");
        int countryId = Integer.parseInt(request.getParameter("countryId"));
        
        CityDAO dao = new CityDAO(connection);
        dao.add(city,countryId);
        
        response.sendRedirect("controller?action=listCities");
    }
    
    private void showEditCityForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        CityDAO cityDao = new CityDAO(connection);
        CountryDAO countryDao = new CountryDAO(connection);
        
        City city = cityDao.get(id);
        List<Country> countries = countryDao.get();
        
        request.setAttribute("city", city);
        request.setAttribute("countries", countries);
        request.getRequestDispatcher("/editCity.jsp").forward(request, response);
    }
    
    private void editCity(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String cityName = request.getParameter("city");
        int countryId = Integer.parseInt(request.getParameter("countryId"));
        
        CityDAO dao = new CityDAO(connection);
        dao.edit(id,cityName);
        
        response.sendRedirect("controller?action=listCities");
    }
    
    private void deleteCity(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        CityDAO dao = new CityDAO(connection);
        dao.delete(id);
        
        response.sendRedirect("controller?action=listCities");
    }
    
    @Override
    public void destroy() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}