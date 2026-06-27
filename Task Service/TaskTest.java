// Ryan Anderson
// 5.30.2026
// TaskTest

/*
 * This software is designed to test the functionality  
 * and exception handling of the Task program.  
 */


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

	// Test if contructor is functional
	@Test
	void testSuccessTask() throws Exception {
		Task newTask = new Task("1", "Laundry", "Wash, dry and fold.");

		assertNotNull(newTask.getTaskId());
		assertNotNull(newTask.getTaskName());
		assertNotNull(newTask.getTaskDescription());
		
		assertEquals("1", newTask.getTaskId());
		assertEquals("Laundry", newTask.getTaskName());
		assertEquals("Wash, dry and fold.", newTask.getTaskDescription());
	}
	
	// Test if constructor fails with null arguments
	@Test
	void testFailConstructorNull() throws Exception {
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {new Task(null, "Laundry", "Wash, dry and fold.");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {new Task("1", null, "Wash, dry and fold.");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {new Task("1", "Laundry", null);});
	}
	
	// Test if constructor fails with short arguments
	@Test
	void testFailConstructorShort() throws Exception {
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {new Task("", "Laundry", "Wash, dry and fold.");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {new Task("1", "", "Wash, dry and fold.");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {new Task("1", "Laundry", "");});
		
	}
	
	// Test if constructor fails with long arguments
	@Test
	void testFailConstructorLong() throws Exception {
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {new Task("112233445566778899", "Laundry", "Wash, dry and fold.");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {new Task("1", "LaundryLaundryLaundry", "Wash, dry and fold.");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {new Task("1", "Laundry", "Wash, dry and fold.Wash, dry and fold.Wash, dry and fold.Wash, dry and fold.");});
		
	}
	
	// Test if setTaskName() method is functional
	@Test
	void testSuccessSetTaskName() throws Exception {
		Task newTask = new Task("1", "Laundry", "Wash, dry and fold.");
		
		newTask.setTaskName("Clothes");
		
		assertEquals("Clothes", newTask.getTaskName());
		
	}
	
	// Test if setTaskDescription() method is functional
	@Test 
	void testSuccessSetTaskDescription() throws Exception {
		Task newTask = new Task("1", "Laundry", "Wash, dry and fold.");
		
		newTask.setTaskDescription("Sort, Fold, Put Away.");

		assertEquals("Sort, Fold, Put Away.", newTask.getTaskDescription());
	}
	
	// Test if setTaskName() method fails with null, short, or long arguments
	@Test
	void testFailSetName() throws Exception {
		Task newTask = new Task("1", "Laundry", "Wash, dry and fold.");
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTask.setTaskName(null);});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTask.setTaskName("");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTask.setTaskName("SchtoltenheimReinbackIII");});
			
	}
	
	// Test if setTaskDescription() method fails with null, short, or long arguments
	@Test
	void testFailSetDescription() throws Exception {
		Task newTask = new Task("1", "Laundry", "Wash, dry and fold.");
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTask.setTaskDescription(null);});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTask.setTaskDescription("");});
		Assertions.assertThrows(IllegalArgumentException.class, () -> {newTask.setTaskDescription("This is the song that never ends.  It just goes on and on my friends.  Some people started singing it not know what it was.  And we'll continue singing it forever just because this is the ...");});
	}
	
	
	
	
}
