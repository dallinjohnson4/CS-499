package test;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import project.Task;
import project.TaskService;

class TaskServiceTest {
	TaskService testObject = new TaskService();
	
	@BeforeEach
	void addTestTask () {
		testObject.addNewTask("12345", "Name", "Description");
	}
	
	@Test
	void testGetTasksSortedByName() {
	    testObject.addNewTask("2", "alpha task", "First alphabetically");
	    testObject.addNewTask("1", "Alpha Task", "Same name, lower ID tie-breaker");
	    testObject.addNewTask("3", "Zebra task", "Last alphabetically");

	    List<Task> sorted = testObject.getTasksSortedByName();

	    Assertions.assertEquals(4, sorted.size());
	    Assertions.assertEquals("1", sorted.get(0).getTaskId());
	    Assertions.assertEquals("2", sorted.get(1).getTaskId());
	    Assertions.assertEquals("12345", sorted.get(2).getTaskId());
	    Assertions.assertEquals("3", sorted.get(3).getTaskId());
	}
	
	@Test
	void testAddNewTask() {
		
		Assertions.assertTrue(testObject.getItem("12345").getTaskId().equals("12345"));
		Assertions.assertTrue(testObject.getItem("12345").getName().equals("Name"));
		Assertions.assertTrue(testObject.getItem("12345").getDescription().equals("Description"));
	}
	
	@Test
	void testAddNewTaskInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.addNewTask("12345", "Name", "Description");
		});
	}
	
	@Test
	void testUpdateName() {
		testObject.updateName("12345", "John");
		
		Assertions.assertTrue(testObject.getItem("12345").getName().equals("John"));
	}
	
	@Test
	void testUpdateNameInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.updateName("1234512345", "John");
		});
	}
	
	@Test
	void testUpdateDescription() {
		testObject.updateDescription("12345", "NewDescription");
		
		Assertions.assertTrue(testObject.getItem("12345").getDescription().equals("NewDescription"));
	}
	
	@Test
	void testUpdateDescriptionInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.updateDescription("1234512345", "Invalid");
		});
	}
	
	@Test
	void testRemoveInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.deleteTask("WrongID");
		});
	}
	
	@Test
	void testRemove() {
		testObject.deleteTask("12345");
		
		Assertions.assertNull(testObject.getItem("12345"));
	}
}
