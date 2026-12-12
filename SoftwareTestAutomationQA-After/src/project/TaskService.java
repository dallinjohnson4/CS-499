package project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TaskService extends BaseService<Task> {
	
	public void addNewTask(String id, String name, String description) {
		Task taskToAdd = new Task(id, name, description);
		super.addItem(taskToAdd.getTaskId(), taskToAdd);
	}
	
	public void deleteTask (String id) {
		super.deleteItem(id);
	}
	
	public void updateName (String id, String data) {
		getRequiredItem(id).setName(data);
	}
	
	public void updateDescription(String id, String data) {
		getRequiredItem(id).setDescription(data);
	}
	
	public List<Task> getTasksSortedByName() {
	    List<Task> sortedTasks = new ArrayList<>(items.values());
	    sortedTasks.sort(
	        Comparator.comparing(Task::getName, String.CASE_INSENSITIVE_ORDER)
	                  .thenComparing(Task::getTaskId)
	    );
	    return Collections.unmodifiableList(sortedTasks);
	}
}
