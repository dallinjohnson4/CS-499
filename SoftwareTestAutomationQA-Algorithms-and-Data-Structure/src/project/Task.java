package project;

public class Task {
	private final String taskId;
	private String name;
	private String description;
	
	public Task(String taskId, String name, String description)
	{
		Verify.verifyId(taskId);

		Verify.verifyName(name);

		Verify.verifyDescription(description);
		
		this.taskId = taskId;
		this.name = name;
		this.description = description;
	}
	
	public String getTaskId() {
		return taskId;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		Verify.verifyName(name);
		
		this.name = name;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		Verify.verifyDescription(description);
		
		this.description = description;
	}
}
