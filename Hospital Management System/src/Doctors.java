import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctors {

	private Connection connection;
	
	public Doctors(Connection connection) {
		this.connection = connection;
	}
	
	public void viewDoctor() {
		// Code to view doctor to the database
		String query = "SELECT * FROM doctors";
		PreparedStatement preparedStatement;
		try {
			preparedStatement = connection.prepareStatement(query);
			ResultSet resultSet = preparedStatement.executeQuery();
			while (resultSet.next()) {
				int id = resultSet.getInt("ID");
				String name = resultSet.getString("Name");
				int age = resultSet.getInt("Age");
				String specialization = resultSet.getString("Specialization");
				String gender = resultSet.getString("Gender");
				System.out.println("ID: " + id + ", Name: " + name + ", Specialization: " + specialization);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public boolean getDoctorByID(int doctorID) {
		// Code to book appointment to the database
		String query = "SELECT * FROM doctors WHERE ID = ?";
		PreparedStatement preparedStatement;
		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, doctorID); // Example: Get doctor with ID 1
			ResultSet resultSet = preparedStatement.executeQuery();
			if (resultSet.next()) {
				return true;
				} else {
					return false;
				}
		}
	catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		
	}
		return false;
		
	}
}
