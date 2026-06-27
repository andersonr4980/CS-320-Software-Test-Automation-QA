// Ryan Anderson
// 6.6.2026
// Appointment

// This software is designed to create and manage Appointment information. 

import java.util.Date;

public class Appointment {

	private final String appointmentId;
	private Date appointmentDate;
	private String description;
	
	public Appointment(String appointmentId, Date appointmentDate, String description) {
		
		// Input validation
		if (appointmentId == null || appointmentId.length() < 1 || appointmentId.length() > 10) {
			throw new IllegalArgumentException("Appointment ID is invalid.");
		}
		
		// Set appointmentId here, as there is setter method
		this.appointmentId = appointmentId; 
		
		setAppointmentDate(appointmentDate);
		setAppointmentDescription(description);
		
	}
	
	// Getter method for appointmentId
	public String getAppointmentId() {
		return appointmentId;
	}
	
	// Getter method for Date
	public Date getAppointmentDate() {
		return appointmentDate;
	}
	
	// Setter method for Date
	public void setAppointmentDate(Date appointmentDate) {
		
		// Creates a Date object with current date/time to use for comparison
		Date now = new Date();
		
		// Input validation
		if(appointmentDate == null|| appointmentDate.before(now)) {
			throw new IllegalArgumentException("Date entered is invalid.");
		}
		
		this.appointmentDate = appointmentDate;
	}
	
	// Getter method for description
	public String getAppointmentDescription() {
		return description; 
	}
	
	// Setter method for description
	public void setAppointmentDescription(String description) {
		
		// Input validation
		if (description == null || description.length() < 1 || description.length() > 50) {
			throw new IllegalArgumentException("Description entered is invalid.");
		}
		
		this.description = description;
	}
}
