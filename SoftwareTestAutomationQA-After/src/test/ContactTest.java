package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import project.Contact;

class ContactTest {
	private Contact contact;

	@BeforeEach
	void setUp() {
		contact = new Contact("1234512345", "Name", "Last", "0000000000", "Address");
	}

	@Test
	void testContactCreation() {
		Assertions.assertTrue(contact.getContactID().equals("1234512345"));
		Assertions.assertTrue(contact.getFirstName().equals("Name"));
		Assertions.assertTrue(contact.getLastName().equals("Last"));
		Assertions.assertTrue(contact.getPhone().equals("0000000000"));
		Assertions.assertTrue(contact.getAddress().equals("Address"));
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
	void testContactIdInvalid() {
	    Assertions.assertThrows(IllegalArgumentException.class, () -> {
	        new Contact(null, "Name", "Last", "0000000000", "Address");
	    });
	    Assertions.assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("12345123456", "Name", "Last", "0000000000", "Address");
	    });
	}

	@Test
	void testSetFirstNameValid() {
		contact.setFirstName("20Characters-lekfigj");
	    Assertions.assertEquals("20Characters-lekfigj", contact.getFirstName());
	}

	@Test
	void testSetFirstNameInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("21Characters-lekfigjt"));
	}

	@Test
	void testSetLastNameValid() {
		contact.setLastName("20Characters-lekfigj");
	    Assertions.assertEquals("20Characters-lekfigj", contact.getLastName());
	}

	@Test
	void testSetLastNameInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> contact.setLastName("21Characters-lekfigjt"));
	}

	@Test
	void testSetPhoneValid() {
		contact.setPhone("8002566987");
	    Assertions.assertEquals("8002566987", contact.getPhone());
	}

	@Test
	void testSetPhoneInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> contact.setPhone("80025669873"));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> contact.setPhone("NotNumbers"));
	}

	@Test
	void testSetAddressValid() {
		contact.setAddress("30Characters-lekfigjdflbmnziux");
	    Assertions.assertEquals("30Characters-lekfigjdflbmnziux", contact.getAddress());
	}

	@Test
	void testSetAddressInvalid() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
	    Assertions.assertThrows(IllegalArgumentException.class, () -> contact.setAddress("31Characters-lekfigjdflbmnziuxf"));
	}

}
