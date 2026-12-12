package test;

import java.time.LocalDate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import project.Appointment;

class AppointmentTest{
	static LocalDate today = LocalDate.now();
	static LocalDate tomorrow = today.plusDays(1);
	static Appointment appointment = new Appointment("1234512345", tomorrow, "Description");
	
	@BeforeAll
	static void testContact() {
		Assertions.assertTrue(appointment.getAppointmentId().equals("1234512345"));
		Assertions.assertTrue(appointment.getAppointmentDate().equals(tomorrow));
		Assertions.assertTrue(appointment.getDescription().equals("Description"));
	}

	@Test
	void testAppointmentIdLength() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			appointment = new Appointment("12345123456", tomorrow, "Description");
		});
	}
	
	@Test
	void testAppointmentIdNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			appointment = new Appointment(null, tomorrow, "Description");
		});
	}

	@Test
	void testAppointmentDateInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			appointment = new Appointment("1234512345", today, "Description");
		});
	}
	
	@Test
	void testAppointmentDateNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			appointment = new Appointment("1234512345", null, "Description");
		});
	}

	@Test
	void testAppointmentDescriptionLength() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			appointment = new Appointment("1234512345", tomorrow, "ThisDescriptionIsTooLongAndThatIsHardToDoBecauseItMustBeLongerThan50CharactersAndThatIsALotOf"
					+ "CharactersToTypeForThisTest");
		});
	}
	
	@Test
	void testAppointmentDescriptionNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			appointment = new Appointment("1234512345", tomorrow, null);
		});
	}
}
