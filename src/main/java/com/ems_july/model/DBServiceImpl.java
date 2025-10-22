package com.ems_july.model;

import java.sql.*;

public class DBServiceImpl implements DBService {
	
	
private Connection con;
private Statement stmnt;
	@Override
	public void connectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/emsdb","root","Baan@786");
			stmnt = con.createStatement();
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		

	}

	@Override
	public boolean verifyLogin(String email, String password) {
		try {
			 ResultSet result = stmnt.executeQuery("select * from user where email = '"+email+"' and password = '"+password+"'");
			 return result.next();
		
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	
		return false;
	}

	@Override
	public int getUserByEmail(String email) {
		try {
			 ResultSet result = stmnt.executeQuery("select * from user where email = '"+email+"' ");
			 if(result.next()) {
				 int userId = result.getInt(1);
				 return userId;
			 }
			 
		
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return 0;
	}

	public void saveRegistration(String name, String course, String email, String mobile, int userId) {
		try {
			stmnt.executeUpdate("insert into registration(name,course,email,mobile,user_id) values ('"+name+"', '"+course+"','"+email+"', '"+mobile+"', '"+userId+"')");
			 
		
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public ResultSet getRegistrationByUserId(int userId) {
		try {
			 ResultSet result = stmnt.executeQuery("select * from registration where user_id = '"+userId+"' ");
			 
				 return result;
			 
			 
		
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return null;
	}

	public void deleteRegistrationById(int id) {
		try {
			stmnt.executeUpdate("Delete  from registration where id = '"+id+"'");
			 
		
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
