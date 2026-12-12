package project;

import java.time.LocalDate;
import java.util.HashMap;

public class AppointmentService {
	public HashMap<String, Appointment> mapOfAppointments = new HashMap<String, Appointment>();
	
	public void addNewAppointment(String Id, LocalDate appointmentDate, String description) {
		if (mapOfAppointments.get(Id) != null) {
			throw new IllegalArgumentException("This ID is not unique");
		}
		
		Appointment appointmentToAdd = new Appointment(Id, appointmentDate, description);
		mapOfAppointments.put(appointmentToAdd.getAppointmentId(), appointmentToAdd);
	}
	
	public void deleteAppointment(String Id) {
		mapOfAppointments.remove(Id);
	}
}
