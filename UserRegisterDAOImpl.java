package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import com.tap.dao.UserRegisterDAO;
import com.tap.model.User;

public class UserRegisterDAOImpl implements UserRegisterDAO {

	private static final String URL = "jdbc:mysql://localhost:3306/user_registration";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "bhoomi123";
	private static final String INSERT_USER = "INSERT INTO user (firstname, lastname, email, phonenumber, address, password, createdDate)"
			+ "VALUES (?,?,?,?,?,?,?) ";

	@Override
	public int addUser(User user) {
		
		int res = 0;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USER);
			
			preparedStatement.setString(1, user.getFirstName() );
			preparedStatement.setString(2, user.getLastName());
			preparedStatement.setString(3, user.getEmail());
			preparedStatement.setString(4, user.getPhonenumber());
			preparedStatement.setString(5, user.getAddress());
			preparedStatement.setString(6, user.getPassword());
			preparedStatement.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			
			res = preparedStatement.executeUpdate();
			
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}

}
