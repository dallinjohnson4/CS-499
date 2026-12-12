package project;

public class Contact {
	private String contactID;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	public Contact(String contactID, String firstName, String lastName, String phone, String address) {
		verifyContactId(contactID);
		
		verifyFirstName(firstName);
		
		verifyLastName(lastName);
		
		verifyPhone(phone);
		
		verifyAddress(address);
		
		this.contactID = contactID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}
	
	public String getContactID () {
		return this.contactID;
	}
	
	public void setFirstName (String firstName) {
		verifyFirstName(firstName);
		
		this.firstName = firstName;
	}
	
	public String getFirstName () {
		return this.firstName;
	}
	
	public void setLastName (String lastName) {
		verifyLastName(lastName);
		
		this.lastName = lastName;
	}
	
	public String getLastName () {
		return this.lastName;
	}
	
	public void setPhone (String phone) {
		verifyPhone(phone);
		
		this.phone = phone;
	}
	
	public String getPhone () {
		return this.phone;
	}
	
	public void setAddress (String address) {
		verifyAddress(address);
		
		this.address = address;
	}
	
	public String getAddress () {
		return this.address;
	}
	
	private void verifyContactId(String contactId) {
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Invalid ID");
		}
	}
	
	private void verifyFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid first name");
		}
	}
	
	private void verifyLastName(String lastName) {
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid last name");
		}
	}
	
	private void verifyPhone(String phone) {
		if (phone == null || phone.length() > 10 || phone.length() < 10) {
			throw new IllegalArgumentException("Invalid phone number");
		} else {
			for (int i = 0; i < phone.length(); i++) {
				if (!Character.isDigit(phone.charAt(i))) {
					throw new IllegalArgumentException("Phone number contains a character that is not a digit");
				}
			}
		}
	}
	
	private void verifyAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address");
		}
	}
}
