package test;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import project.Appointment;
import project.AppointmentService;

class AppointmentServiceTest {
	static LocalDate today = LocalDate.now();
	static LocalDate tomorrow = today.plusDays(1);
	AppointmentService testObject = new AppointmentService();
	
	@BeforeEach
	void addTestAppointment () {
		testObject.addNewAppointment("12345", tomorrow, "Description");
	}
	
	@Test
	void testGetAppointmentsInRange() {
	    LocalDate day2 = today.plusDays(2);
	    LocalDate day3 = today.plusDays(3);
	    LocalDate day5 = today.plusDays(5);

	    testObject.addNewAppointment("2", day3, "Third day");
	    testObject.addNewAppointment("3", day2, "Second day");
	    testObject.addNewAppointment("4", day5, "Fifth day");

	    List<Appointment> results = testObject.getAppointmentsInRange(tomorrow, day3);

	    Assertions.assertEquals(3, results.size());
	    Assertions.assertEquals("12345", results.get(0).getAppointmentId());
	    Assertions.assertEquals("3", results.get(1).getAppointmentId());
	    Assertions.assertEquals("2", results.get(2).getAppointmentId());
	}

	@Test
	void testGetAppointmentsInRangeAfterDelete() {
	    testObject.deleteAppointment("12345");
	    List<Appointment> results = testObject.getAppointmentsInRange(tomorrow, today.plusDays(5));
	    Assertions.assertTrue(results.isEmpty());
	}

	@Test
	void testGetAppointmentsInRangeInvalid() {
	    Assertions.assertThrows(IllegalArgumentException.class, () -> {
	        testObject.getAppointmentsInRange(null, tomorrow);
	    });
	    Assertions.assertThrows(IllegalArgumentException.class, () -> {
	        testObject.getAppointmentsInRange(tomorrow, null);
	    });
	    Assertions.assertThrows(IllegalArgumentException.class, () -> {
	        testObject.getAppointmentsInRange(today.plusDays(3), tomorrow);
	    });
	}

	@Test
	void testAppointmentCreation() {
		Assertions.assertTrue(testObject.getItem("12345").getAppointmentId().equals("12345"));
		Assertions.assertTrue(testObject.getItem("12345").getAppointmentDate().equals(tomorrow));
		Assertions.assertTrue(testObject.getItem("12345").getDescription().equals("Description"));
	}
	
	@Test
	void testAddAppointmentInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.addNewAppointment("12345", tomorrow, "Description");
		});
	}
	
	@Test
	void testRemoveInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.deleteAppointment("WrongID");
		});
	}
	
	@Test
	void testRemove() {
		testObject.deleteAppointment("12345");
		
		Assertions.assertNull(testObject.getItem("12345"));
	}

}
