package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import project.Contact;

class ContactTest {
	static Contact contact = new Contact("1234512345", "Name", "Last", "0000000000", "Address");
	
	@BeforeAll
	static void testContact() {
		Assertions.assertTrue(contact.getContactID().equals("1234512345"));
		Assertions.assertTrue(contact.getFirstName().equals("Name"));
		Assertions.assertTrue(contact.getLastName().equals("Last"));
		Assertions.assertTrue(contact.getPhone().equals("0000000000"));
		Assertions.assertTrue(contact.getAddress().equals("Address"));
	}

	@Test
	void testContactIdLength() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact = new Contact("12345123456", "Name", "Last", "0000000000", "Address");
		});
	}
	
	@Test
	void testContactIdNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact = new Contact(null, "Name", "Last", "0000000000", "Address");
		});
	}
	
	@Test
	void testContactFirstNameLength() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setFirstName("NameIsTooLong");
		});
	}
	
	@Test
	void testContactFirstNameNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setFirstName(null);
		});
	}
	
	@Test
	void testContactLastNameLength() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setLastName("LastIsTooLong");
		});
	}
	
	@Test
	void testContactLastNameNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setLastName(null);
		});
	}
	
	@ParameterizedTest 
	@ValueSource(strings = {"123456789", "12345678901", "0NotDigits"}) 
	@NullSource 
	void testInvalidPhoneNumbers(String testValue){ 
		Assertions.assertThrows(IllegalArgumentException.class, () -> { 
	      new Contact("1", "John", "Doe", testValue, "123 Main St"); 
	   }); 
	}
	
	@Test
	void testContactAddressLength() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setAddress("AddressIsWayTooLongSeriouslyBro");
		});
	}
	
	@Test
	void testContactAddressNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setAddress(null);
		});
	}

}
