package studentManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CRUD {
	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5432/studentManagementSystem?user=postgres&password=root";
		Scanner scanner = new Scanner(System.in);
		System.out.println("1. Save \n2. Fetch All Student \n3. Fetch Student By ID \n4. Delete Student \n5. Update Student \n6. Exit");
		int option = scanner.nextInt();
		
		switch(option) {
		case 1:
			try {
				Class.forName("org.postgresql.Driver");
				Connection connection = DriverManager.getConnection(url);
				String query = "insert into student values(?, ?, ?)";
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				System.out.println("Enter the count of students: ");
				int count = scanner.nextInt();
				for(int i = 1 ; i <= count ; i++) {
					System.out.println("Enter student id: ");
					int id = scanner.nextInt();
					preparedStatement.setInt(1, id);
					
					System.out.println("Enter student name: ");
					String name = scanner.next();
					preparedStatement.setString(2, name);
					
					System.out.println("Enter college name: ");
					String collegeName = scanner.next();
					preparedStatement.setString(3, collegeName);
					
					preparedStatement.addBatch();
				}
				preparedStatement.executeBatch();
				connection.close();
				System.out.println("Saved Successfully");
			}catch(ClassNotFoundException e) {
				e.printStackTrace();
			}catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		case 2:
			try {
				Class.forName("org.postgresql.Driver");
				Connection connection = DriverManager.getConnection(url);
				String query = "select * from student";
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				ResultSet resultSet = preparedStatement.executeQuery();
				while(resultSet.next()) {
					System.out.println(resultSet.getInt(1));
					System.out.println(resultSet.getString(2));
					System.out.println(resultSet.getString(3));
				}
				connection.close();
			}catch(ClassNotFoundException e) {
				e.printStackTrace();
			}catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		case 3:
			try {
				Class.forName("org.postgresql.Driver");
				Connection connection = DriverManager.getConnection(url);
				String query = "select * from student where id = ?";
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				System.out.println("Enter student id: ");
				int id = scanner.nextInt();
				preparedStatement.setInt(1, id);
				ResultSet resultSet = preparedStatement.executeQuery();
				while(resultSet.next()) {
					System.out.println(resultSet.getInt(1));
					System.out.println(resultSet.getString(2));
					System.out.println(resultSet.getString(3));
				}
				connection.close();
			}catch(ClassNotFoundException e) {
				e.printStackTrace();
			}catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		case 4:
			try {
				Class.forName("org.postgresql.Driver");
				Connection connection = DriverManager.getConnection(url);
				String query = "delete from student where id = ?";
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				System.out.println("Enter student id: ");
				int id = scanner.nextInt();
				preparedStatement.setInt(1, id);
				preparedStatement.execute();
				connection.close();
				System.out.println("Deletd Successfully");
			}catch(ClassNotFoundException e) {
				e.printStackTrace();
			}catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		case 5:
			try {
				Class.forName("org.postgresql.Driver");
				Connection connection = DriverManager.getConnection(url);
				String query = "update student set name = ? where id = ?";
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				
				System.out.println("Enter the new name: ");
				String name = scanner.next();
				preparedStatement.setString(1, name);
				
				System.out.println("Enter the id: ");
				int id = scanner.nextInt();
				preparedStatement.setInt(2, id);
				
				preparedStatement.execute();
				connection.close();
				System.out.println("Updated Successfully");
			}catch(ClassNotFoundException e) {
				e.printStackTrace();
			}catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		case 6:
			System.out.println("Thank You");
		}
		scanner.close();
	}
}
