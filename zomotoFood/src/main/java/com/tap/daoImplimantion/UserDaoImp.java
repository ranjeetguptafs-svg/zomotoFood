package com.tap.daoImplimantion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDao; 
import com.tap.model.User;
import com.tap.utility.DBConnection;

public class UserDaoImp implements UserDao {
	@Override
	public void addUser(User user) {
		    
	    String INSRT_USER_QUERY="INSERT into user (name,username,password,email,phone,address,role) values(?,?,?,?,?,?,?)";
      try(Connection connection=DBConnection.getConnection();
    		  PreparedStatement ptsmt=connection.prepareStatement(INSRT_USER_QUERY); ) {
          ptsmt.setString(1, user.getName());
          ptsmt.setString(2, user.getUsername());
          ptsmt.setString(3, user.getPassword());
          ptsmt.setString(4, user.getEmail());
          ptsmt.setString(5, user.getPhone());
          ptsmt.setString(6, user.getAddress());
          ptsmt.setString(7, user.getRole());
          int res=ptsmt.executeUpdate();
           
	} catch (SQLException e) {
		  e.printStackTrace();
	}
	
	}

	
	
	
	
	@Override
	public User getUser(int userId) {
		
		  String GET_USER_QUERY="SELECT * from user where userId=? ";
		 
		  User user=null;
		  try( Connection connection=DBConnection.getConnection();
				  PreparedStatement ptsmt=connection.prepareStatement(GET_USER_QUERY);
) {
		  ptsmt.setInt(1, userId);
		  
		  ResultSet res=ptsmt.executeQuery();
		  
		  String name=res.getString("name");
		  String username=res.getString("username");
		  String password=res.getString("password");
		  String email=res.getString("email");
		  String phone=res.getString("phone");
		  String address=res.getString("address");
		  String role=res.getString("role");
		  
		  user=new User(userId, name, username, password, email, phone, address, role, null, null);
		  
		  }catch (SQLException e) {
			e.printStackTrace();
		}
		return user;
		
		
	}
	
	
	
	public User getUserByUsername(String username) {

	    String QUERY = "SELECT * FROM user WHERE username=?";
	    User user = null;

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement pstmt = con.prepareStatement(QUERY)) {

	        pstmt.setString(1, username);
	        ResultSet res = pstmt.executeQuery();

	        if (res.next()) {
	            user = new User(
	                res.getInt("userId"),
	                res.getString("name"),
	                res.getString("username"),
	                res.getString("password"),
	                res.getString("email"),
	                res.getString("phone"),
	                res.getString("address"),
	                res.getString("role"),
	                null,
	                null
	            );
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return user;
	}






	@Override
	public void updateUser(User user) {
		
		String UPDATE_USER_QUERY="UPDATE user set name=?,username=?, password=?, email=?, phone=?, address=?, role=? ";
		
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement ptsmt=connection.prepareStatement(UPDATE_USER_QUERY);
				) {
			
			 ptsmt.setString(1, user.getName());
			 ptsmt.setString(1, user.getPassword());
			 ptsmt.setString(1, user.getPhone());
			 ptsmt.setString(1, user.getAddress());
			 ptsmt.setString(1, user.getRole());
			 
			 ptsmt.executeUpdate();
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}






	@Override
	public void deleteUser(int userId) {
		
		String DELETE_USER_QUERY="DELETE from user where userId=?";
		
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement ptsmt=connection.prepareStatement(DELETE_USER_QUERY); ){
			
			ptsmt.setInt(1, userId);
			ptsmt.executeUpdate();
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
		
	}






	@Override
	public List<User> getAllUsers() {
           
		  String GET_ALL_USER_QUERY="SELECT * from user where userId=? ";
		  User user=null;
		  
		  ArrayList<User> userList=new ArrayList<User>();
		  
		  try(Connection connection=DBConnection.getConnection();
				  
			Statement statement=connection.createStatement(); 
	){
			  
			  ResultSet res=statement.executeQuery(GET_ALL_USER_QUERY);
			  
			  while(res.next()) {
				  int userId=res.getInt("userId");
				  String name=res.getString("name");
				  String username=res.getString("username");
				  String password=res.getString("password");
				  String email=res.getString("email");
				  String phone=res.getString("phone");
				  String address=res.getString("address");
				  String role=res.getString("role");
				  user=new User(userId, name, username, password, email, phone, address, role, null, null);
				  userList.add(user);
			  }
			  
			  
		  }catch (SQLException e) {
			   e.printStackTrace();
		}
		
		
		
		
		
		return userList;
	}
	
	
	
	
}
