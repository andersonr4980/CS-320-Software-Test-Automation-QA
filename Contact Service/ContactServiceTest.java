// Ryan Anderson
// 5.24.2026
// ContactServiceTest

/*
 * This software is designed to test the functionality  
 * and exception handling of the ContactService program.  
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {
	
	private ContactService testContacts;
	
	@BeforeEach
	void setup() throws Exception {
		testContacts = new ContactService();
	}
	
	@Test
	void testSuccessContact() throws Exception {
		
		testContacts.addNewContact("1", "Ryan", "Anderson", "7818675309", "123 Main St");
		testContacts.addNewContact("2", "Al", "Roker", "9783392187", "13 Elm St");
		
		Contact tempContact = testContacts.getContact("1");
		assertEquals("1", tempContact.getID());
		assertEquals("Ryan", tempContact.getFirstName());
		assertEquals("Anderson", tempContact.getLastName());
		assertEquals("7818675309", tempContact.getPhone());
		assertEquals("123 Main St", tempContact.getAddress());
		
		tempContact = testContacts.getContact("2");
		assertEquals("2", tempContact.getID());
		assertEquals("Al", tempContact.getFirstName());
		assertEquals("Roker", tempContact.getLastName());
		assertEquals("9783392187", tempContact.getPhone());
		assertEquals("13 Elm St", tempContact.getAddress());
		
	}
	
	@Test
	void testFailContactID() throws Exception {
		
		testContacts.addNewContact("1", "Ryan", "Anderson", "7818675309", "123 Main St");
		testContacts.addNewContact("2", "Al", "Roker", "9783392187", "13 Elm St");
		
	    assertThrows(Exception.class, () -> {testContacts.addNewContact("1", "Dave", "Thomas", "9788914985", "1 Maple St");});
				
	}
	
	@Test
	void testSuccessDeleteContact() throws Exception {
		
		testContacts.addNewContact("1", "Ryan", "Anderson", "7818675309", "123 Main St");
		testContacts.addNewContact("2", "Al", "Roker", "9783392187", "13 Elm St");
		
		testContacts.deleteContact("1");
		
		assertThrows(IllegalArgumentException.class, () -> {testContacts.getContact("1");});
	
		
	}
	
	@Test
	void testFailDeleteContact() throws Exception {
		
		testContacts.addNewContact("1", "Ryan", "Anderson", "7818675309", "123 Main St");
		testContacts.addNewContact("2", "Al", "Roker", "9783392187", "13 Elm St");
		
		assertThrows(IllegalArgumentException.class, () -> {testContacts.deleteContact("3");});
	}

	@Test
	void testSuccessUpdate() throws Exception {
		ContactService testContacts = new ContactService();
		
		testContacts.addNewContact("1", "Ryan", "Anderson", "7818675309", "123 Main St");
		testContacts.addNewContact("2", "Al", "Roker", "9783392187", "13 Elm St");
		
		testContacts.updateContactFirstName("1", "Matthew");
		testContacts.updateContactLastName("1", "Lawson");
		testContacts.updatePhone("1", "1112223333");
		testContacts.updateAddress("1", "88 Miller Road");
		
		
		Contact tempContact = testContacts.getContact("1");
		assertEquals("Matthew", tempContact.getFirstName());
		assertEquals("Lawson", tempContact.getLastName());
		assertEquals("1112223333", tempContact.getPhone());
		assertEquals("88 Miller Road", tempContact.getAddress());
		
		testContacts.updateContactFirstName("2", "Wendy");
		testContacts.updateContactLastName("2", "McKenna");
		testContacts.updatePhone("2","9998887777");
		testContacts.updateAddress("2", "32 Angel Way");
		
		tempContact = testContacts.getContact("2");
		assertEquals("Wendy", tempContact.getFirstName());
		assertEquals("McKenna", tempContact.getLastName());
		assertEquals("9998887777", tempContact.getPhone());
		assertEquals("32 Angel Way", tempContact.getAddress());

	}
	
	@Test 
	void testFailUpdate() throws Exception {
		ContactService testContacts = new ContactService();
		
		testContacts.addNewContact("1", "Ryan", "Anderson", "7818675309", "123 Main St");
		testContacts.addNewContact("2", "Al", "Roker", "9783392187", "13 Elm St");
		
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updateContactFirstName("3", "Jim");});
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updateContactFirstName("2", "JimminyCrickett");});
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updateContactFirstName("1", null);});
		
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updateContactLastName("33", "Bailey");});
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updateContactLastName("2", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");});
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updateContactLastName("1", null);});
		
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updatePhone("3", "1234567890");});
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updatePhone("2", "2");});
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updatePhone("1", "abcabcabca");});
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updatePhone("1", "12345678910");});
		
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updateAddress("2", "2222222222 aaaaaaaaaa aaaaaaaaaa");});
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updateAddress("3", "abcabcabca");});
		assertThrows(IllegalArgumentException.class, () -> {testContacts.updateAddress("1", null);});
	}
}
