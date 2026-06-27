// Ryan Anderson
// 6.13.2026
// Contact

// This software is designed to create and manage contact information. 

public class Contact {

	private final String contactID;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;

	
	public Contact(String contactID, String fName, String lName, String phoneNum, String stAddress) throws Exception {
		
		// no setter method, as contactID is immutable
		
		if(contactID == null || contactID.length() < 1 || contactID.length() > 10) {
			throw new IllegalArgumentException ("Contact ID is invalid.");
		}
		
		this.contactID = contactID;
		
		// use setter methods to avoid redundant code
		setFirstName(fName);
		setLastName(lName);
		setPhone(phoneNum);
		setAddress(stAddress);
		
	}
	
	public String getID() {
		return contactID;
	}
	
	public void setFirstName(String firstName) throws Exception{
		
		// Input validation
		if(firstName == null || firstName.length()< 1 || firstName.length() > 10) {
			throw new IllegalArgumentException("First Name is invalid.");
		}
		
		this.firstName = firstName;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public void setLastName(String lastName) throws Exception{
		
		// Input validation
		if(lastName == null || lastName.length()< 1 || lastName.length() > 10) {
			throw new IllegalArgumentException("Last Name is invalid.");
		}
		
		this.lastName = lastName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public void setPhone(String phone) throws Exception {
		
		// Input validation
		if (phone == null || phone.length() != 10 || !phone.matches("\\d{10}")) {
			throw new IllegalArgumentException("Phone is invalid.");
		}
		
		this.phone = phone;
		
	}
	
	public String getPhone() {
		return phone;
	}
	
	public void setAddress(String address) throws Exception {
		
		// Input validation
		if(address == null || address.length() < 1 || address.length() > 30) {
			throw new IllegalArgumentException("Address is invalid.");
		}
		this.address = address;
	}
	
	public String getAddress() {
		return address;
	}
}
