// Ryan Anderson
// 5.24.2026
// ContactTest

/*
 * This software is designed to test the functionality  
 * and exception handling of the Contact program.  
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

private Contact newContact;
private Contact minContact;
private Contact maxContact;

@BeforeEach
void setup() throws Exception {
	newContact = new Contact("1", "Ryan", "Anderson", "8465798552", "123 Main St." );
	minContact = new Contact("2", "R", "A", "8775882300", "1");
	maxContact = new Contact("1234567890", "RRRRRrrrrr", "aaaaaAAAAA", "1234567890", "42 Wallabyway Sydney Australia");
	
	}
	
@Test
void successAddContact() throws Exception {
	
	// Within length boundaries
	assertEquals("1",newContact.getID());
	assertEquals("Ryan",newContact.getFirstName());
	assertEquals("Anderson",newContact.getLastName());
	assertEquals("8465798552",newContact.getPhone());
	assertEquals("123 Main St.",newContact.getAddress());
	
	// Lower length boundary
	assertEquals("2",minContact.getID());
	assertEquals("R",minContact.getFirstName());
	assertEquals("A",minContact.getLastName());
	assertEquals("8775882300",minContact.getPhone());
	assertEquals("1",minContact.getAddress());
	
	// Upper length boundary
	assertEquals("1234567890",maxContact.getID());
	assertEquals("RRRRRrrrrr",maxContact.getFirstName());
	assertEquals("aaaaaAAAAA",maxContact.getLastName());
	assertEquals("1234567890",maxContact.getPhone());
	assertEquals("42 Wallabyway Sydney Australia",maxContact.getAddress());
	
	}
@Test
void failAddContactID() throws Exception {


	assertThrows(IllegalArgumentException.class, () -> {new Contact("", "Ryan", "Anderson", "8775882300", "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact(null, "Ryan", "Anderson", "8775882300", "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("12345678910", "Ryan", "Anderson", "8775882300", "123 Main St");});
	
	}
@Test
void failAddContactFirstName() throws Exception {
	
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", null, "Anderson", "8775882300", "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "", "Anderson", "8775882300", "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "RyanRyanRyan", "Anderson", "8775882300", "123 Main St");});
	
	}
@Test
void failAddContactLastName() throws Exception {
	
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "", "8775882300", "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", null, "8775882300", "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "AndersonAnderson", "8775882300", "123 Main St");});
	
	}
@Test
void failAddContactPhone() throws Exception {
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "Anderson", "", "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "Anderson", null, "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "Anderson", "123456", "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "Anderson", "12345678910", "123 Main St");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "Anderson", "12345A6789", "123 Main St");});
	}

@Test
void faillAddContactAddress() throws Exception {
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "Anderson", "1234567890", "");});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "Anderson", "1234567890", null);});
	assertThrows(IllegalArgumentException.class, () -> {new Contact("2", "Ryan", "Anderson", "1234567890", "123 Main Street123 Main Street123 Main Street");});
	}

@Test
void successGetID() throws Exception {
	
	assertNotNull(newContact.getID());
	assertEquals("1", newContact.getID());
	
	}

@Test
void successGetFirstName() throws Exception {

	assertNotNull(newContact.getFirstName());
	assertEquals("Ryan", newContact.getFirstName());

	}

@Test
void successGetLastName() throws Exception {

	assertNotNull(newContact.getLastName());
	assertEquals("Anderson", newContact.getLastName());
	}

@Test
void successGetPhone() throws Exception {

	assertNotNull(newContact.getPhone());
	assertEquals("8465798552", newContact.getPhone());
	}

@Test
void successGetAddress() throws Exception {

	assertNotNull(newContact.getAddress());
	assertEquals("123 Main St", newContact.getAddress());
	}

@Test
void successSetFirstName() throws Exception {
	
	// Within length boundaries
	newContact.setFirstName("Dave");
	assertNotNull(newContact.getFirstName());
	assertEquals("Dave", newContact.getFirstName());
	
	// Lower boundary
	newContact.setFirstName("A");
	assertNotNull(newContact.getFirstName());
	assertEquals("A", newContact.getFirstName());
	
	// Upper boundary
	newContact.setFirstName("Ryan Ryan ");
	assertNotNull(newContact.getFirstName());
	assertEquals("Ryan Ryan ", newContact.getFirstName());
	
	}

@Test
void successSetLastName() throws Exception {
	
	// Within length boundaries
	newContact.setLastName("Davis");
	assertNotNull(newContact.getLastName());
	assertEquals("Davis", newContact.getLastName());
	
	// Lower boundary
	newContact.setLastName("A");
	assertNotNull(newContact.getLastName());
	assertEquals("A", newContact.getLastName());
	
	// Upper boundary
	newContact.setLastName("Anderrsson");
	assertNotNull(newContact.getLastName());
	assertEquals("Anderrsson", newContact.getLastName());
	}

@Test
void successSetPhone() throws Exception {
	
	newContact.setPhone("8005882300");
	assertNotNull(newContact.getPhone());
	assertEquals("8005882300", newContact.getPhone());
	
	}

@Test
void successSetAddress() throws Exception {
	
	// Within length boundaries
	newContact.setAddress("23 Baker St.");
	assertNotNull(newContact.getAddress());
	assertEquals("23 Baker St.", newContact.getAddress());
	
	// Upper length boundary
	newContact.setAddress("42 Wallabyway Sydney Australia");
	assertNotNull(newContact.getAddress());
	assertEquals("42 Wallabyway Sydney Australia", newContact.getAddress());
	
	// Lower length boundary
	newContact.setAddress("A");
	assertNotNull(newContact.getAddress());
	assertEquals("A", newContact.getAddress());
	}

@Test
void failFirstName() throws Exception {
	
	assertThrows(IllegalArgumentException.class, () -> {newContact.setFirstName(null);});
	assertThrows(IllegalArgumentException.class, () -> {newContact.setFirstName("");});
	assertThrows(IllegalArgumentException.class, () -> {newContact.setFirstName("RyanRyanRyan");});
	
	}

@Test
void failLastName() throws Exception {
	
	assertThrows(IllegalArgumentException.class, () -> {newContact.setLastName(null);});
	assertThrows(IllegalArgumentException.class, () -> {newContact.setLastName("");});
	assertThrows(IllegalArgumentException.class, () -> {newContact.setLastName("AndersonAnderson");});
	
	}

@Test
void failPhone() throws Exception {
	
	assertThrows(IllegalArgumentException.class, () -> {newContact.setPhone(null);});
	assertThrows(IllegalArgumentException.class, () -> {newContact.setPhone("");});
	assertThrows(IllegalArgumentException.class, () -> {newContact.setPhone("AndersonAnderson");});
	
	}

@Test
void failAddress() throws Exception {
	
	assertThrows(IllegalArgumentException.class, () -> {newContact.setAddress(null);});
	assertThrows(IllegalArgumentException.class, () -> {newContact.setAddress("");});
	assertThrows(IllegalArgumentException.class, () -> {newContact.setAddress("12345678910 Massachusetts Avenue");});
	}

}
