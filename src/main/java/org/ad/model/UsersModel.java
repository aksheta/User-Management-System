package org.ad.model;
import java.util.List;
import org.ad.config.DatabaseConfig;
import org.ad.entity.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class UsersModel {
	public List<User> listuser(){
		List<User> listusers = new ArrayList<User>();
		//Connection:
		Connection connect= DatabaseConfig.getConnection();
		Statement stmt=null;
		ResultSet rs=null;
		// creating query
		String query= "Select * from users";
		try {
			stmt = connect.createStatement();
			// executing statement
			rs = stmt.executeQuery(query);
			while (rs.next()) {
				listusers.add(new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("email") ));
			}
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return listusers;
	}
	
	public void addUser(User newUser) {
		Connection connect= null;
		PreparedStatement statement = null;
		try {
			connect = DatabaseConfig.getConnection();
			String username = newUser.getUsername();
			String email = newUser.getEmail();
			String query= "INSERT INTO users (username, email) VALUES (?, ?)";
			statement = connect.prepareStatement(query);
			statement.setString(1, username);
			statement.setString(2, email);
			statement.execute();
		}catch (SQLException e){
			e.printStackTrace();
		}
	}
	public void updateUser(User updatedUser) {
		Connection connect= null;
		PreparedStatement statement = null;
		try {
			connect = DatabaseConfig.getConnection();
			int userId = updatedUser.getUsers_id();
			String username = updatedUser.getUsername();
			String email = updatedUser.getEmail();
			String query= "UPDATE users SET username = ?, email = ? WHERE user_id = ?";
			statement = connect.prepareStatement(query);
			statement.setString(1, username);
			statement.setString(2, email);
			statement.setInt(3, userId);
			statement.execute();
		}catch (SQLException e){
			e.printStackTrace();
		}
	}
	
	public void deleteUser(int userID) {
		Connection connect= null;
		PreparedStatement statement = null;
		try {
			connect = DatabaseConfig.getConnection();
			String query= "delete from users where user_id= ?";
			statement = connect.prepareStatement(query);
			statement.setInt(1, userID);
			statement.execute();
		}catch (SQLException e){
			e.printStackTrace();
		}
	}		
}
