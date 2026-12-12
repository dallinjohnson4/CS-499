package test;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import project.Contact;
import project.ContactService;

class ContactServiceTest {
	ContactService testObject = new ContactService();
	
	@BeforeEach
	void addTestContact () {
		testObject.addNewContact("12345", "Name", "Last", "0000000000", "Address");
	}
	
	@Test
	void testSearchByNamePrefix() {
	    testObject.addNewContact("2", "Jonathan", "Smith", "1111111111", "100 Main St");
	    testObject.addNewContact("3", "Alice", "Johnson", "2222222222", "200 Oak Ave");

	    List<Contact> results = testObject.searchByNamePrefix("jo");
	    Assertions.assertEquals(2, results.size());
	}

	@Test
	void testSearchByNamePrefixSynchronizesOnUpdateAndDelete() {
	    testObject.updateFirstName("12345", "Michael");

	    Assertions.assertTrue(testObject.searchByNamePrefix("Nam").isEmpty());
	    Assertions.assertEquals(1, testObject.searchByNamePrefix("Mic").size());

	    testObject.deleteContact("12345");
	    Assertions.assertTrue(testObject.searchByNamePrefix("Mic").isEmpty());
	}

	@Test
	void testSearchByNamePrefixInvalid() {
	    Assertions.assertThrows(IllegalArgumentException.class, () -> {
	        testObject.searchByNamePrefix(null);
	    });
	    Assertions.assertThrows(IllegalArgumentException.class, () -> {
	        testObject.searchByNamePrefix("   ");
	    });
	}

	@Test
	void testAddNewContact() {
		
		Assertions.assertTrue(testObject.getItem("12345").getContactID().equals("12345"));
		Assertions.assertTrue(testObject.getItem("12345").getFirstName().equals("Name"));
		Assertions.assertTrue(testObject.getItem("12345").getLastName().equals("Last"));
		Assertions.assertTrue(testObject.getItem("12345").getPhone().equals("0000000000"));
		Assertions.assertTrue(testObject.getItem("12345").getAddress().equals("Address"));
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
		
		Assertions.assertTrue(testObject.getItem("12345").getFirstName().equals("John"));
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
		
		Assertions.assertTrue(testObject.getItem("12345").getLastName().equals("Doe"));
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
		
		Assertions.assertTrue(testObject.getItem("12345").getPhone().equals("1234567890"));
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
		
		Assertions.assertTrue(testObject.getItem("12345").getAddress().equals("First Drive"));
	}
	
	@Test
	void testUpdateAddressInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.updateAddress("1234512345", "First Drive");
		});
	}
	
	@Test
	void testRemoveInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			testObject.deleteContact("WrongID");
		});
	}
	
	@Test
	void testRemove() {
		testObject.deleteContact("12345");
		
		Assertions.assertNull(testObject.getItem("12345"));
	}

}
