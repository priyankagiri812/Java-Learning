import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class HospitalManagement {
	
	private static final String url = "jdbc:mysql://localhost:3306/hospital";
	private static final String username="root";
	private static final String password="password";
	static Scanner scanner = new Scanner(System.in);

	public static void main(String args[]){
		
		try {
			Connection conn = DriverManager.getConnection(url, username, password);
			if(conn != null) {
				System.out.println("Connected to the database successfully!");
				Patient patient = new Patient(conn);
				Doctors doctor = new Doctors(conn);
				while(true) {
					System.out.println("\n***Hospital Management System***");
					System.out.println("1. Add Patient");
					System.out.println("2. View Patients");
					System.out.println("3. View Doctors");
					System.out.println("4. Book Appointment");
					System.out.println("3. Exit");
					int choice = scanner.nextInt();
					
					switch(choice) {
						case 1:
							patient.addPatient();
							break;
						case 2:
							patient.viewPatients();
							break;
						case 3:
							doctor.viewDoctor();
							break;
						case 4:
							bookAppointment(patient, doctor, conn);
							break;
						case 5:
							System.out.println("Exiting...");
							conn.close();
							return;
						default:
							System.out.println("Invalid choice. Please try again.");
					}				}
				
			}
			else {
				System.out.println("Failed to connect to the database.");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public static void bookAppointment(Patient patienr, Doctors doctor, Connection conn) {
		System.out.print("Enter patient ID: ");
		int patientID = scanner.nextInt();
		
		System.out.print("Enter doctor ID: ");
		int doctorID = scanner.nextInt();
		
		System.out.print("Enter appointment date (YYYY-MM-DD): ");
		String appointmentDate = scanner.next();
		
		try {
			String query = "INSERT INTO appointments(patient_id,doctor_id,appointment_date) VALUES (?, ?, ?)";
			PreparedStatement preparedStatement = conn.prepareStatement(query);
			preparedStatement.setInt(1, patientID);
			preparedStatement.setInt(2, doctorID);
			preparedStatement.setString(3, appointmentDate);
			
			int affectedRows = preparedStatement.executeUpdate();
			if (affectedRows > 0) {
				System.out.println("Appointment booked successfully.");
			} else {
				System.out.println("Failed to book appointment.");
			}
			conn.close();
		} catch (Exception e) {
			System.out.println("Error booking appointment: " + e.getMessage());
		}
		
	}
}
