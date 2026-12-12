package project;

import java.util.HashMap;

public class TaskService {
	public HashMap<String, Task> mapOfTasks = new HashMap<String, Task>();
	
	public void addNewTask(String Id, String name, String description) {
		if (mapOfTasks.get(Id) != null) {
			throw new IllegalArgumentException("This ID is not unique");
		}
		
		Task taskToAdd = new Task(Id, name, description);
		mapOfTasks.put(taskToAdd.getTaskId(), taskToAdd);
	}
	
	public void deleteTask (String Id) {
		mapOfTasks.remove(Id);
	}
	
	public void updateName (String Id, String data) {
		Task taskToChange = mapOfTasks.get(Id);
		
		if (taskToChange == null) {
			throw new IllegalArgumentException("This ID is not in use");
		}
		
		taskToChange.setName(data);
	}
	
	public void updateDescription(String Id, String data) {
		Task taskToChange = mapOfTasks.get(Id);
		
		if (taskToChange == null) {
			throw new IllegalArgumentException("This ID is not in use");
		}
		
		taskToChange.setDescription(data);
	}
}
