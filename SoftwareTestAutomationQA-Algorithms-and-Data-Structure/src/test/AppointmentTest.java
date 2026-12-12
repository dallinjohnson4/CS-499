package test;

import java.time.LocalDate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.Appointment;

class AppointmentTest{
	private Appointment appointment;
	static LocalDate today = LocalDate.now();
	static LocalDate tomorrow = today.plusDays(1);

	@BeforeEach
	void setUp() {
		appointment = new Appointment("1234512345", tomorrow, "Description");
	}

	@Test
	void testAppointmentCreation() {
		Assertions.assertTrue(appointment.getAppointmentId().equals("1234512345"));
		Assertions.assertTrue(appointment.getAppointmentDate().equals(tomorrow));
		Assertions.assertTrue(appointment.getDescription().equals("Description"));
	}

	@Test
	void testSetAppointmentDateValid() {
		appointment.setAppointmentDate(today.plusDays(2));
	    Assertions.assertEquals(today.plusDays(2), appointment.getAppointmentDate());
	}

	@Test
	void testSetAppointmentDateInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> appointment.setAppointmentDate(null));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> appointment.setAppointmentDate(today.minusDays(1)));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> appointment.setAppointmentDate(today));
	}

	@Test
	void testSetAppointmentDescriptionValid() {
		appointment.setDescription("50Characters-jfhsntehfjskemdnulaopsefhensuvismehst");
	    Assertions.assertEquals("50Characters-jfhsntehfjskemdnulaopsefhensuvismehst", appointment.getDescription());
	}

	@Test
	void testSetAppointmentDescriptionInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> appointment.setDescription(null));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> appointment.setDescription("51Characters-jfhsntehfjskemdnulaopsefhensuvismehstv"));
	}
	
	@Test
	void testAppointmentIdLength() {
	    Assertions.assertThrows(IllegalArgumentException.class, () -> {
	        new Appointment("12345123456", tomorrow, "Description");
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
