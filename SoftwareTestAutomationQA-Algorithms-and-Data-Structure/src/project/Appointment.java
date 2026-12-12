package project;

import java.time.LocalDate;

public class Appointment {
	private final String appointmentId;
	private LocalDate appointmentDate;
	private String description;
	
	public Appointment(String appointmentId, LocalDate appointmentDate, String description) {
		Verify.verifyId(appointmentId);
		
		Verify.verifyDate(appointmentDate);
		
		Verify.verifyDescription(description);
		
		
		this.appointmentId = appointmentId;
		this.appointmentDate = appointmentDate;
		this.description = description;
	}
	
	public String getAppointmentId () {
		return this.appointmentId;
	}
	
	public void setAppointmentDate (LocalDate appointmentDate) {
		Verify.verifyDate(appointmentDate);
		
		this.appointmentDate = appointmentDate;
	}
	
	public LocalDate getAppointmentDate () {
		return this.appointmentDate;
	}
	
	public void setDescription (String description) {
		Verify.verifyDescription(description);
		
		this.description = description;
	}
	
	public String  getDescription () {
		return this.description;
	}
}
