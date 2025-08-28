package com.training.ducat.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	private static Connection con=null;
	public static Connection getMySqlConnection()
	{
		final String URL=PropertyLoader.getProperty("mysql.url");
		final String DB=PropertyLoader.getProperty("mysql.db");
		final String USERNAME=PropertyLoader.getProperty("mysql.username");
		final String PASSWORD=PropertyLoader.getProperty("mysql.password");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(URL+DB,USERNAME,PASSWORD);
			System.out.println("connected to MySql succesfully!");
		} 
		catch (ClassNotFoundException e) {
			System.out.println("kindly load the Driver! "+e.getMessage());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
	
}
