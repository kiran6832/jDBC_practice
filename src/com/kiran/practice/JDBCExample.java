package com.kiran.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCExample {
	public static void main(String[] args) {
		  String jdbcURL = "jdbc:mysql://localhost:3306/jdbcpractice?useSSL=false&serverTimezone=UTC";
	      String dbUser = "root";
	      String dbPassword = "Mkirankumar@2";
	      try {
	    	  Class.forName("com.mysql.cj.jdbc.Driver");
	    	  
	    	  Connection con=DriverManager.getConnection(jdbcURL,dbUser,dbPassword);
	    	  System.out.println("Connected to MySQL database.");
	    	  
	    	  Statement st=con.createStatement();
	    	  String sql = "SELECT * FROM users";
	    	  ResultSet resultSet = st.executeQuery(sql);
	            while (resultSet.next()) {
	                int id = resultSet.getInt("id");
	                String name = resultSet.getString("name");
	                String email = resultSet.getString("email");
	                System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email);
	            }

	            // Close connections
	            resultSet.close();
	            st.close();
	            con.close();

	      }
	      catch(Exception e) {
	    	  e.printStackTrace();
	    	  
	      }
	}

}
