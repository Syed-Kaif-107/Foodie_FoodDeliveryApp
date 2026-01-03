package com.foodie.daoimp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.foodie.dao.registrationDao;
import com.foodie.model.registration;

public class registrationdaoimp implements registrationDao {
	
	private final static String insert_user = "insert into registration(username,email,password,phone,address,role) "
			+ "values(?,?,?,?,?,?)";
	private final static String getuser=" select * from registration where email = ?";
	int result=0;
   @Override
   public int addUser(registration user) {
	   int result=0;
	   
	   try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/foodieapp", "root", "root");
		PreparedStatement pstmt = conn.prepareStatement(insert_user);
		pstmt.setString(1, user.getUsername());
		pstmt.setString(2, user.getEmail());
		pstmt.setString(3, user.getPassword());
		pstmt.setString(4, user.getPhonenumber());
		pstmt.setString(5, user.getAddress());
		pstmt.setString(6, user.getRole());
		result = pstmt.executeUpdate();
		
	   } catch (ClassNotFoundException e) {
		e.printStackTrace();
	   } catch (SQLException e) {
		e.printStackTrace();
	}
	   return result;
	   
	
}
   
   @Override
   public registration GetUser(String email) 
   {
	   registration user = null;
	   try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/foodieapp", "root", "root");
		PreparedStatement pst = conn.prepareStatement(getuser);
		pst.setString(1, email);
		ResultSet result = pst.executeQuery();
		while(result.next())
		{
			String username1 = result.getString("username");
			String email1 = result.getString("email");
			String password1 = result.getString("password");
			String phone1 = result.getString("phone");
			String address = result.getString("address");
			String role = result.getString("password");
			
		 user = new registration(username1, email1, password1, phone1, address, role);	
		}
		
		
	} catch (ClassNotFoundException e) {
		e.printStackTrace();
	} catch (SQLException e) {
		e.printStackTrace();
	}
	   
	return user;
}
   
}
