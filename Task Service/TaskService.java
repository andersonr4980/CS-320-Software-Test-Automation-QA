import java.util.HashMap;

public class TaskService {

	// A list to store task objects
	private HashMap<String, Task> tasks = new HashMap<>(); 
	
	// Method to create a new task
	public void addNewTask(String taskId, String taskName, String taskDescription) {
		
		if (tasks.containsKey(taskId)) {
			throw new IllegalArgumentException("ID is already in use.");

		}
		else {
			// if no ID match is found, ID is unique.  create new task.
			Task newTask = new Task(taskId, taskName, taskDescription);
		
			// add contact to list of tasks
			tasks.put(taskId, newTask);
		
			System.out.println("Task created.");
		}
		
	}
	
	// Method to delete task with a unique id
	public void deleteTask(String taskId) {
		
		if (tasks.containsKey(taskId)) {
			tasks.remove(taskId);
			System.out.println("Task Id: " + taskId + " removed.");
		}
		else {
			throw new IllegalArgumentException("Task not found.");
		}
	}
	
	// Method to update Task using unique id
	public void updateTaskName(String taskId, String taskName) {
		
		if(tasks.containsKey(taskId)) {
			tasks.get(taskId).setTaskName(taskName);
		}
		else {
			throw new IllegalArgumentException("Task not found.");
		}
	}
	
	public void updateTaskDescription(String taskId, String taskDescription) {
		
		if(tasks.containsKey(taskId)) {
			tasks.get(taskId).setTaskDescription(taskDescription);
		}
		else {
			throw new IllegalArgumentException("Task not found.");
		}
	}
	
	public Task getTask(String taskId) {
		Task tempTask = tasks.get(taskId);
		return tempTask;
	}
}

