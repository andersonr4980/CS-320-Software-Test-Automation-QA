// Ryan Anderson
// 5.30.2026
// TaskServiceTest

/*
 * This software is designed to test the functionality  
 * and exception handling of the TaskService program.  
 */


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {
	
	// Test to ensure constructor is functional
	@Test
	void testSuccessTask() throws Exception {
		
		TaskService newTaskService = new TaskService();
		
		newTaskService.addNewTask("1", "Groceries", "Menu plan and make shopping list.");
		newTaskService.addNewTask("2", "Table", "Count place settings and set table.");
		
		Task tempTask = newTaskService.getTask("1");
		
		assertNotNull(tempTask.getTaskId());
		assertNotNull(tempTask.getTaskName());
		assertNotNull(tempTask.getTaskDescription());
		
		assertEquals("1", tempTask.getTaskId());
		assertEquals("Groceries", tempTask.getTaskName());
		assertEquals("Menu plan and make shopping list.", tempTask.getTaskDescription());	
	
		tempTask = newTaskService.getTask("2");
		
		
		assertNotNull(tempTask.getTaskId());
		assertNotNull(tempTask.getTaskName());
		assertNotNull(tempTask.getTaskDescription());
		
		assertEquals("2", tempTask.getTaskId());
		assertEquals("Table", tempTask.getTaskName());
		assertEquals("Count place settings and set table.", tempTask.getTaskDescription());			
		
	}
	
	// Test if constructor fails with a null argument
	@Test
	void failConstructorNull() throws Exception {
		
		TaskService newTaskService = new TaskService();
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.addNewTask(null, "Laudry", "Wash, Dry and Fold.");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.addNewTask("1", null, "Wash, Dry and Fold.");});	
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.addNewTask("1", "Laudry", null);});
		
	}
	
	// Test if constructor fails with arguments that are too short
	@Test
	void failConstructorShort() throws Exception {
		
		TaskService newTaskService = new TaskService();
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.addNewTask("", "Laudry", "Wash, Dry and Fold.");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.addNewTask("1", "", "Wash, Dry and Fold.");});	
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.addNewTask("1", "Laudry", "");});
		
	}

	// Test if constructor fails with arguments that are too long
	@Test
	void failConstructorLong() throws Exception {
		
		TaskService newTaskService = new TaskService();
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.addNewTask("112266487796652", "Laudry", "Wash, Dry and Fold.");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.addNewTask("1", "Taking the children to go grocery shopping at Market Basket", "Wash, Dry and Fold.");});	
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.addNewTask("1", "Laudry", "BlankBlankBlankBlankBlankBlankBlankBlankBlankBlankBlankBlank");});
		
	}
	
	// Test to ensure the updateTaskName() method is functional
	@Test
	void successNameUpdate() throws Exception {
		
		TaskService newTaskService = new TaskService();
		
		newTaskService.addNewTask("1", "Groceries", "Menu plan and make shopping list.");
		newTaskService.addNewTask("2", "Table", "Count place settings and set table.");
		
		newTaskService.updateTaskName("1", "Shopping");
		newTaskService.updateTaskName("2", "Set the Table");
		
		Task tempTask = newTaskService.getTask("1");
		
		assertEquals("Shopping", tempTask.getTaskName());
		
		tempTask = newTaskService.getTask("2");
		
		assertEquals("Set the Table", tempTask.getTaskName());
		
	}
	
	// Test if updateTaskName() method fails with null, short, or long arguments
	@Test
	void failNameUpdate() throws Exception {
		
		TaskService newTaskService = new TaskService();
		
		newTaskService.addNewTask("1", "Groceries", "Menu plan and make shopping list.");
		newTaskService.addNewTask("2", "Table", "Count place settings and set table.");
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.updateTaskName("1", null);});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.updateTaskName("2", "This name is too long and will throw an exception.");});	
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.updateTaskName("3", "Update nonexistent");});
			
	}
	
	//Test if updateTaskDescription() method is functional
	@Test
	void successDescriptionUpdate() throws Exception {
		
		TaskService newTaskService = new TaskService();
		
		newTaskService.addNewTask("1", "Groceries", "Menu plan and make shopping list.");
		newTaskService.addNewTask("2", "Table", "Count place settings and set table.");
		
		newTaskService.updateTaskDescription("1", "Moop.");
		newTaskService.updateTaskDescription("2", "This is just a test.");
		
		Task tempTask = newTaskService.getTask("1");
		
		assertEquals("Moop.", tempTask.getTaskDescription());
		
		tempTask = newTaskService.getTask("2");
		
		assertEquals("This is just a test.", tempTask.getTaskDescription());
		
	}
	
	// Test if updateTaskDescription() method fails with null, short, or long arguments
	@Test
	void failDescriptionUpdate() {
		
		TaskService newTaskService = new TaskService();
		
		newTaskService.addNewTask("1", "Groceries", "Menu plan and make shopping list.");
		newTaskService.addNewTask("2", "Table", "Count place settings and set table.");
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.updateTaskDescription("1", null);});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.updateTaskDescription("2", "This task description is by far too verbose and should definitely throw an exception.");});	
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.updateTaskDescription("3", "Update nonexistent");});
			
	}
	
	// Test if deleteTask() method is functional
	@Test
	void successDeleteTask() throws Exception {
		
		TaskService newTaskService = new TaskService();
		
		newTaskService.addNewTask("1", "Groceries", "Menu plan and make shopping list.");
		newTaskService.addNewTask("2", "Table", "Count place settings and set table.");
		newTaskService.addNewTask("3", "Sweep", "Sweep the stairs and hallway.");
		
		newTaskService.deleteTask("1");
		
		// Task 2 should now be first
		
		assertEquals(null, newTaskService.getTask("1"));
	}
	
	// Test if deleteTask() method fails with null or invalid arguments
	@Test
	void failDeleteTask() throws Exception {
		
		TaskService newTaskService = new TaskService();
		
		newTaskService.addNewTask("1", "Groceries", "Menu plan and make shopping list.");
		newTaskService.addNewTask("2", "Table", "Count place settings and set table.");
		newTaskService.addNewTask("3", "Sweep", "Sweep the stairs and hallway.");
		
		// 01 and 1 are numerically equivalent, but not equal strings.  01 should throw exception 
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.deleteTask("01");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.deleteTask("4");});		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.deleteTask(null);});
		
		newTaskService.deleteTask("3");
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTaskService.deleteTask("3");});		
	}
	
	
}
