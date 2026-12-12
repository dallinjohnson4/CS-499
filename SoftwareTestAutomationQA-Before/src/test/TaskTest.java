package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import project.Task;

class TaskTest {

static Task task = new Task("1234512345", "Name", "Description");
	
	@BeforeAll
	static void testContact() {
		Assertions.assertTrue(task.getTaskId().equals("1234512345"));
		Assertions.assertTrue(task.getName().equals("Name"));
		Assertions.assertTrue(task.getDescription().equals("Description"));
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

}
