package project;

import java.util.HashMap;

public class ContactService {
	public HashMap<String, Contact> mapOfContacts = new HashMap<String, Contact>();
	
	public void addNewContact(String Id, String firstName, String lastName, String phone, String address) {
		if (mapOfContacts.get(Id) != null) {
			throw new IllegalArgumentException("This ID is not unique");
		}
		
		Contact contactToAdd = new Contact(Id, firstName, lastName, phone, address);
		mapOfContacts.put(contactToAdd.getContactID(), contactToAdd);
	}
	
	public void deleteContact (String Id) {
		mapOfContacts.remove(Id);
	}
	
	public void updateLastName (String Id, String data) {
		Contact contactToChange = mapOfContacts.get(Id);
		
		if (contactToChange == null) {
			throw new IllegalArgumentException("This ID is not in use");
		}
		
		contactToChange.setLastName(data);
	}
	
	public void updatePhone (String Id, String data) {
		Contact contactToChange = mapOfContacts.get(Id);
		
		if (contactToChange == null) {
			throw new IllegalArgumentException("This ID is not in use");
		}
		
		contactToChange.setPhone(data);
	}
	
	public void updateAddress (String Id, String data) {
		Contact contactToChange = mapOfContacts.get(Id);
		
		if (contactToChange == null) {
			throw new IllegalArgumentException("This ID is not in use");
		}
		
		contactToChange.setAddress(data);
	}
	
	public void updateFirstName (String Id, String data) {
		Contact contactToChange = mapOfContacts.get(Id);
		
		if (contactToChange == null) {
			throw new IllegalArgumentException("This ID is not in use");
		}
		
		contactToChange.setFirstName(data);
	}
}
