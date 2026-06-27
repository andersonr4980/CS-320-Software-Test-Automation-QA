// Ryan Anderson
// 5.30.2026
// Task

// This software is designed to create and manage Task information. 


public class Task {

	private final String taskId;
	private String taskName;
	private String taskDescription;
	
	// Constructor
	public Task(String taskId, String taskName, String taskDescription) {
		
		//Input validation
		if(taskId == null || taskId.length() < 1 || taskId.length() > 10) {
			throw new IllegalArgumentException ("Task ID is invalid.");
		}
		
		this.taskId = taskId;
		
		setTaskName(taskName);
		setTaskDescription(taskDescription);
		
	}
	
	// Method to retrieve task ID
	public String getTaskId() {
		return taskId;
	}
	
	// Method to set task name
	public void setTaskName(String taskName) {
		
		// Input validation
		if(taskName == null || taskName.length() < 1 || taskName.length() > 20) {
			throw new IllegalArgumentException ("Task Name is invalid.");
		}
		this.taskName = taskName;
	}
	
	// Method to retrieve task name
	public String getTaskName() {
		return taskName;
	}
	
	// Method to set task description
	public void setTaskDescription(String taskDescription) {
		
		// Input validation
		if(taskDescription == null || taskDescription.length() < 1 || taskDescription.length() > 50) {
			throw new IllegalArgumentException ("Task Name is invalid.");
		}
		
		this.taskDescription = taskDescription;
	}
	
	// Method to retrieve task description
	public String getTaskDescription() {
		return taskDescription;
	}
}
