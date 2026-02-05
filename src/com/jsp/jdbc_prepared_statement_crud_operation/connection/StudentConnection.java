package com.jsp.jdbc_prepared_statement_crud_operation.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class StudentConnection 
{
	
	public static Connection getStudentConnection()
	{
		// Step-1 Load or Register Driver
		
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
				} 
				catch (ClassNotFoundException e) 
				{
					e.printStackTrace();
				}
				//Step-2 Create Connection
				
				try 
				{
					Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc-03:30", "root", "root");
					return connection;
				} 
				catch (SQLException e)
				{
					
					e.printStackTrace();
					return null;
				}
				
		
	}
	

}
