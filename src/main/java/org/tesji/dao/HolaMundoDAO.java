package org.tesji.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.tesji.db.DBConexion;

public class HolaMundoDAO {
	public boolean guardarSaludo(String name, String email) {
		
		String sql = "INSERT INTO saludos(name, email) VALUES (?, ?)";

        try (Connection c = DBConexion.get();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
        } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			return false;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			return false;
		}
        
        System.out.println("Guardado en la base de datos: " + name);
	
        return true;
	}
}
