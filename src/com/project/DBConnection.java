package com.project;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;

	public class DBConnection {
		public static Connection getConnection() throws SQLException
		{
			Connection con = null;
			try {
				//Driver register
				Class.forName("com.mysql.cj.jdbc.Driver");
			     con = DriverManager.getConnection("jdbc:mysql://localhost/atmdb","root","purva@123");
				if(con!=null)
				{
					System.out.println("Connected....");
				}
			} catch (ClassNotFoundException | SQLException e) {
				System.out.println("Connection Failed..");
				e.printStackTrace();
			}
			return con;	
		}
	}

	
