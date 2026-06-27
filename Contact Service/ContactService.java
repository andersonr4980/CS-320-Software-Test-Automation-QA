// Ryan Anderson
// 5.24.2026
// ContactService


// This software is designed to create, update, and delete contact objects.



import java.util.HashMap;



public class ContactService {

	private HashMap<String, Contact> contacts = new HashMap<>(); 
	
	
	public void addNewContact(String ID, String fName, String lName, String phone, String address) throws Exception {	
			if (contacts.containsKey(ID)) {
				throw new IllegalArgumentException("ID is already in use.");

			}
			else {
				// if no ID match is found, ID is unique.  create new contact.
				Contact newContact = new Contact(ID, fName, lName, phone, address);
			
				// add contact to list of contacts
				contacts.put(ID, newContact);
			
				System.out.println("Contact created.");
			}
			
		}
	
	// Delete contact with a unique id
	public void deleteContact(String ID) throws Exception{
		
		if (contacts.containsKey(ID)) {
			contacts.remove(ID);
			System.out.println("Task Id: " + ID + " removed.");
		}
		else {
			throw new IllegalArgumentException("Contact not found.");
		}

	}
	
	// Update contact using unique id
	public void updateContactFirstName(String ID, String fName) throws Exception {
		
		if(contacts.containsKey(ID)) {
			contacts.get(ID).setFirstName(fName);
		}
		else {
			throw new IllegalArgumentException("Contact not found.");
		}
	}
	
	public void updateContactLastName(String ID, String lName) throws Exception {
		
		if(contacts.containsKey(ID)) {
			contacts.get(ID).setLastName(lName);
		}
		else {
			throw new IllegalArgumentException("Contact not found.");
		}
	}
	
	public void updatePhone(String ID, String phone) throws Exception {
		
		if(contacts.containsKey(ID)) {
			contacts.get(ID).setPhone(phone);
		}
		else {
			throw new IllegalArgumentException("Contact not found.");
		}
	}
	
	public void updateAddress(String ID, String address) throws Exception {
		
		
		if(contacts.containsKey(ID)) {
			contacts.get(ID).setAddress(address);
		}
		else {
			throw new IllegalArgumentException("Contact not found.");
		}
	}
	public Contact getContact(String ID) {
		Contact tempContact = contacts.get(ID);
		return tempContact;
	}
}
