package project;

import java.time.LocalDate;

public class Appointment {
	private String appointmentId;
	private LocalDate appointmentDate;
	private String description;
	
	public Appointment(String appointmentId, LocalDate appointmentDate, String description) {
		verifyAppointmentId(appointmentId);
		
		verifyAppointmentDate(appointmentDate);
		
		verifyDescription(description);
		
		this.appointmentId = appointmentId;
		this.appointmentDate = appointmentDate;
		this.description = description;
	}
	
	public String getAppointmentId () {
		return this.appointmentId;
	}
	
	public void setAppointmentDate (LocalDate appointmentDate) {
		verifyAppointmentDate(appointmentDate);
		
		this.appointmentDate = appointmentDate;
	}
	
	public LocalDate getAppointmentDate () {
		return this.appointmentDate;
	}
	
	public void setDescription (String description) {
		verifyDescription(description);
		
		this.description = description;
	}
	
	public String  getDescription () {
		return this.description;
	}
	
	private void verifyAppointmentId(String appointmentId) {
		if (appointmentId == null || appointmentId.length() > 10) {
			throw new IllegalArgumentException("Invalid ID");
		}
	}
	
	private void verifyAppointmentDate(LocalDate appointmentDate) {
		if (appointmentDate == null || appointmentDate.isBefore(LocalDate.now()) || appointmentDate.equals(LocalDate.now())) {
			throw new IllegalArgumentException("Invalid date");
		}
	}
	
	private void verifyDescription(String description) {
		if (description == null || description.length() > 50) {
			throw new IllegalArgumentException("Invalid description");
		}
	}
}
