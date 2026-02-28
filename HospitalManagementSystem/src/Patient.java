import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {

	private Connection connection;
	Scanner scanner = new Scanner(System.in);
	
	public Patient(Connection connection) {
		this.connection = connection;
	}
	
	public void addPatient() throws SQLException {
		System.out.print("Enter patient name: ");
		String name = scanner.nextLine();
		
		System.out.print("Enter patient age: ");
		int age = scanner.nextInt();
		
		System.out.print("Enter patient gender: ");
		String gender = scanner.next();
		
		System.out.print("Enter patient address: ");
		String address = scanner.next();
		
		try {
			String query = "INSERT INTO patients(Name, Age, Gender, Address) VALUES (?, ?, ?, ?)";

			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setString(1, name);
			preparedStatement.setInt(2, age);
			preparedStatement.setString(3, gender);
			preparedStatement.setString(4, address);
			
			int affectedRows = preparedStatement.executeUpdate();
			if (affectedRows > 0) {
				System.out.println("Patient added successfully.");
			} else {
				System.out.println("Failed to add patient.");
			}
			} catch (SQLException e) {
				System.out.println("Error adding patient: " + e.getMessage());
			}
		
	}
	
	public void viewPatients() throws SQLException {
		String query = "SELECT * FROM patients";
		PreparedStatement preparedStatement = connection.prepareStatement(query);
		ResultSet resultSet = preparedStatement.executeQuery();
		
		System.out.println("Patient List:");
		while (resultSet.next()) {
			int id = resultSet.getInt("ID");
			String name = resultSet.getString("Name");
			int age = resultSet.getInt("Age");
			String gender = resultSet.getString("Gender");
			String address = resultSet.getString("Address");
			
			System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age + ",Gender: " + gender + ", Address: " + address);
}
			
}
	
}
