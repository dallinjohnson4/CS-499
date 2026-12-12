package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.Task;

class TaskTest {

	private Task task;

	@BeforeEach
	void setUp() {
	    task = new Task("1234512345", "Name", "Description");
	}

	@Test
	void testTaskCreation() {
	    Assertions.assertEquals("1234512345", task.getTaskId());
	    Assertions.assertEquals("Name", task.getName());
	    Assertions.assertEquals("Description", task.getDescription());
	}

	@Test
	void testTaskIdLength() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			task = new Task("12345123456", "Name", "Description");
		});
	}
	
	@Test
	void testTaskIdNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			task = new Task(null, "Name", "Description");
		});
	}
	
	@Test
	void testTaskNameLength() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			task = new Task("1234512345", "NameIsFarTooLongItShouldNotBeThisLong", "Description");
		});
	}
	
	@Test
	void testTaskNameNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			task = new Task("1234512345", null, "Description");
		});
	}
	
	@Test
	void testTaskDescriptionLength() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			task = new Task("1234512345", "Name", "TaskDescriptionIsFarTooLongItShouldNotBeThisLong"
					+ "ItKeepsGoingOnAndOnUntilItIsMuchMoreThan50Characters");
		});
	}
	
	@Test
	void testTaskDescriptionNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			task = new Task("1234512345", "Name", null);
		});
	}

	@Test
	void testSetNameValid() {
		task.setName("20Characters-lekfigj");
	    Assertions.assertEquals("20Characters-lekfigj", task.getName());
	}

	@Test
	void testSetNameInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> task.setName(null));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> task.setName("21Characters-lekfigjt"));
	}

	@Test
	void testSetDescriptionValid() {
		task.setDescription("50Characters-jfhsntehfjskemdnulaopsefhensuvismehst");
	    Assertions.assertEquals("50Characters-jfhsntehfjskemdnulaopsefhensuvismehst", task.getDescription());
	}

	@Test
	void testSetDescriptionInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> task.setDescription("51Characters-jfhsntehfjskemdnulaopsefhensuvismehstv"));
	}
}
