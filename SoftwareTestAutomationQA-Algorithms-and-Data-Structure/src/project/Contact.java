package project;

public class Contact {
	private final String contactID;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	public Contact(String contactID, String firstName, String lastName, String phone, String address) {
		Verify.verifyId(contactID);
		
		Verify.verifyName(firstName);
		
		Verify.verifyName(lastName);
		
		Verify.verifyPhone(phone);
		
		Verify.verifyAddress(address);
		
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
		Verify.verifyName(firstName);
		
		this.firstName = firstName;
	}
	
	public String getFirstName () {
		return this.firstName;
	}
	
	public void setLastName (String lastName) {
		Verify.verifyName(lastName);
		
		this.lastName = lastName;
	}
	
	public String getLastName () {
		return this.lastName;
	}
	
	public void setPhone (String phone) {
		Verify.verifyPhone(phone);
		
		this.phone = phone;
	}
	
	public String getPhone () {
		return this.phone;
	}
	
	public void setAddress (String address) {
		Verify.verifyAddress(address);
		
		this.address = address;
	}
	
	public String getAddress () {
		return this.address;
	}
}
