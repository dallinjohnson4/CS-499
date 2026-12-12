package test;

import java.time.LocalDate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.AppointmentService;

class AppointmentServiceTest {
	static LocalDate today = LocalDate.now();
	static LocalDate tomorrow = today.plusDays(1);
	AppointmentService testObject = new AppointmentService();
	
	@BeforeEach
	void addTestContact () {
		testObject.addNewAppointment("12345", tomorrow, "Description");
	}

	@Test
	void testAddNewTask() {
		
		Assertions.assertTrue(testObject.mapOfAppointments.get("12345").getAppointmentId().equals("12345"));
		Assertions.assertTrue(testObject.mapOfAppointments.get("12345").getAppointmentDate().equals(tomorrow));
		Assertions.assertTrue(testObject.mapOfAppointments.get("12345").getDescription().equals("Description"));
	}
	
	@Test
	void testAddNewTaskInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.addNewAppointment("12345", tomorrow, "Description");
		});
	}
	
	@Test
	void testRemoveInvalid() {
		testObject.deleteAppointment("WrongID");
		
		Assertions.assertTrue(testObject.mapOfAppointments.get("12345").getAppointmentId().equals("12345"));
	}
	
	@Test
	void testRemove() {
		testObject.deleteAppointment("12345");
		
		Assertions.assertNull(testObject.mapOfAppointments.get("12345"));
	}

}
