package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import project.ContactService;

class ContactServiceTest {
	ContactService testObject = new ContactService();
	
	@BeforeEach
	void addTestContact () {
		testObject.addNewContact("12345", "Name", "Last", "0000000000", "Address");
	}

	@Test
	void testAddNewContact() {
		
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getContactID().equals("12345"));
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getFirstName().equals("Name"));
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getLastName().equals("Last"));
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getPhone().equals("0000000000"));
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getAddress().equals("Address"));
	}
	
	@Test
	void testAddNewContactInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.addNewContact("12345", "Name", "Last", "0000000000", "Address");
		});
	}
	
	@Test
	void testUpdateFirstName() {
		testObject.updateFirstName("12345", "John");
		
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getFirstName().equals("John"));
	}
	
	@Test
	void testUpdateFirstNameInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.updateFirstName("1234512345", "John");
		});
	}
	
	@Test
	void testUpdateLastName() {
		testObject.updateLastName("12345", "Doe");
		
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getLastName().equals("Doe"));
	}
	
	@Test
	void testUpdateLastNameInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.updateLastName("1234512345", "Doe");
		});
	}
	
	@Test
	void testUpdatePhone() {
		testObject.updatePhone("12345", "1234567890");
		
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getPhone().equals("1234567890"));
	}
	
	@Test
	void testUpdatePhoneInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.updatePhone("1234512345", "1234567890");
		});
	}
	
	@Test
	void testUpdateAddress() {
		testObject.updateAddress("12345", "First Drive");
		
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getAddress().equals("First Drive"));
	}
	
	@Test
	void testUpdateAddressInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.updateAddress("1234512345", "First Drive");
		});
	}
	
	@Test
	void testRemoveInvalid() {
		testObject.deleteContact("WrongID");
		
		Assertions.assertTrue(testObject.mapOfContacts.get("12345").getContactID().equals("12345"));
	}
	
	@Test
	void testRemove() {
		testObject.deleteContact("12345");
		
		Assertions.assertNull(testObject.mapOfContacts.get("12345"));
	}

}
