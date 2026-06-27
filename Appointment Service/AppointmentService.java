// Ryan Anderson
// 6.7.2026
// AppointmentService

// This class creates an appointment service, to manage appointments. 

import java.util.Date;
import java.util.HashMap;

public class AppointmentService {

	// To store appointment objects
	private HashMap<String, Appointment> apts = new HashMap<>(); 
	
	// Method to create a new appointment and add to hashmap
	public void addNewAppointment(String aptId, Date aptDate, String aptDescription) {
		
		// checks if ID is already in use
		if (apts.containsKey(aptId)) {
			throw new IllegalArgumentException("ID is already in use.");

		}
		else {
			// if no ID match is found, ID is unique.  create new appointment.
			Appointment newAppointment = new Appointment(aptId, aptDate, aptDescription);
		
			// add appointment to list of appointments
			apts.put(aptId, newAppointment);
		
			System.out.println("Appointment created.");
		}
		
	}
	
	// Method to delete appointment with a unique id
	public void deleteAppointment(String aptId) {
		
		if (apts.containsKey(aptId)) {
			apts.remove(aptId);
			System.out.println("Appointment Id: " + aptId + " removed.");
		}
		else {
			throw new IllegalArgumentException("Appointment not found.");
		}
	}
	
	// Method to retrieve appointment
	public Appointment getAppointment(String aptId) {
			
		// Input validation
		if (!apts.containsKey(aptId)) {
			throw new IllegalArgumentException("Appointment not found. ");
		}
		Appointment tempApt= apts.get(aptId);
		
		return tempApt;
	}
	
}
