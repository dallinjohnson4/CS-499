package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import project.TaskService;

class TaskServiceTest {
	TaskService testObject = new TaskService();
	
	@BeforeEach
	void addTestContact () {
		testObject.addNewTask("12345", "Name", "Description");
	}

	@Test
	void testAddNewTask() {
		
		Assertions.assertTrue(testObject.mapOfTasks.get("12345").getTaskId().equals("12345"));
		Assertions.assertTrue(testObject.mapOfTasks.get("12345").getName().equals("Name"));
		Assertions.assertTrue(testObject.mapOfTasks.get("12345").getDescription().equals("Description"));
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
		
		Assertions.assertTrue(testObject.mapOfTasks.get("12345").getName().equals("John"));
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
		
		Assertions.assertTrue(testObject.mapOfTasks.get("12345").getDescription().equals("NewDescription"));
	}
	
	@Test
	void testUpdateDescriptionInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.updateDescription("1234512345", "Invalid");
		});
	}
	
	@Test
	void testRemoveInvalid() {
		testObject.deleteTask("WrongID");
		
		Assertions.assertTrue(testObject.mapOfTasks.get("12345").getTaskId().equals("12345"));
	}
	
	@Test
	void testRemove() {
		testObject.deleteTask("12345");
		
		Assertions.assertNull(testObject.mapOfTasks.get("12345"));
	}
}
