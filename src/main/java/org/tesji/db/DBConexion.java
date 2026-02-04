package org.tesji.db;

import java.sql.Connection;
import java.sql.DriverManager;


public class DBConexion {
	
	public static Connection get() throws Exception {
		Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/tesji",
            "postgres",
            "sasa"
        );
    }
	

}
