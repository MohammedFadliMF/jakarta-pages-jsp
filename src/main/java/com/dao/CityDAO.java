package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.domain.City;

public class CityDAO {
	private Connection connection;
	
	public CityDAO(Connection connection) {
		this.connection=connection;
	}

	public  List<City> get() {
		List<City> cities= new ArrayList<City>();
		try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT city_id, city,country_id,last_update FROM city")) {

            while (rs.next()) {
                City c = new City(rs.getInt("city_id"),rs.getString("city"),rs.getInt("country_id"),rs.getTimestamp("last_update"));
                cities.add(c);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return cities;
	}
	
	
	public  City get(int id) {
	    City city = null;
	    String sql = "SELECT city_id, city,country_id,last_update FROM city WHERE city_id = ?";
	    
	    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
	        
	        stmt.setInt(1, id);
	        
	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                city = new City(
	                    rs.getInt("city_id"), 
	                    rs.getString("city"),
	                    rs.getInt("country_id"),
	                    rs.getTimestamp("last_update")
	                );
	            }
	        }
	    } catch (SQLException e) {
	        System.err.println("Erreur lors de la récupération du pays ID: " + id);
	        e.printStackTrace();
	    }
	    return city;
	}
	
	public int add(String city,int country_id) throws SQLException{
	    String sql = "INSERT INTO city (city,country_id,last_update) VALUES (?,?,NOW())";
	    
	    try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	        
	        stmt.setString(1, city);
	        stmt.setInt(2, country_id);
	        int rowsAffected = stmt.executeUpdate();
	        // INSERT → retourne 1 

	        if (rowsAffected > 0) {
	            // Récupérer l'ID auto-généré
	            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
	                if (generatedKeys.next()) {
	                    return generatedKeys.getInt(1);
	                }
	            }
	        }
	        
	    } catch (SQLException e) {
	        System.err.println("Erreur lors de l'ajout du city: " + e.getMessage());
	        e.printStackTrace();
	    }
        throw new SQLException("L'insertion du city a échoué, aucune ligne affectée.");

	}
	
	public boolean edit(int id, String city) {
	    String sql = "UPDATE city SET city = ?,last_update = NOW() WHERE city_id = ?";
	    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
	        
	        stmt.setString(1, city);
	        stmt.setInt(2, id);
	        
	        int rowsAffected = stmt.executeUpdate();
	        // UPDATE → retourne le nombre de lignes modifiées  
	        return rowsAffected > 0;
	        
	    } catch (SQLException e) {
	        System.err.println("Erreur lors de la modification du city ID: " + id);
	        e.printStackTrace();
	        return false;
	    }
	}
	
	public boolean delete(int id) {
		String sql="DELETE from city where city_id=?";
		
		try(PreparedStatement stmt=connection.prepareStatement(sql)){
			
			stmt.setInt(1, id);
	        // DELETE → retourne le nombre de lignes supprimées
			int rowsAffected= stmt.executeUpdate();
			return rowsAffected > 0;
		}catch(SQLException e) {
			 System.err.println("Erreur lors de la suppresion du city ID: " + id);
		        e.printStackTrace();
		        return false;
		}
	}
}
