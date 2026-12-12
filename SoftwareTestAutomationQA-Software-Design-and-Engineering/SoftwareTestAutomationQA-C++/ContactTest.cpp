#pragma once
#include "pch.h"
#include "Contact.h"
#include <ctime>
#include <stdexcept>
#include <gtest/gtest.h>

/* This class tests every method of the Contact class and ensures that they are working as expected.
* It checks that variables cannot be left empty or filled with incorrect data. It watches for expected values and exceptions. */
class ContactTest : public ::testing::Test {
protected:
	Contact contact = Contact("1234512345", "Name", "Last", "0000000000", "Address");
};

class ContactParamTest : public ContactTest,
	public ::testing::WithParamInterface<std::string> {
};

TEST_F(ContactTest, testContact) {
	EXPECT_EQ(contact.getContactID(), "1234512345");
	EXPECT_EQ(contact.getFirstName(), "Name");
	EXPECT_EQ(contact.getLastName(), "Last");
	EXPECT_EQ(contact.getPhone(), "0000000000");
	EXPECT_EQ(contact.getAddress(), "Address");
}

TEST_F(ContactTest, testContactIdLength) {
	EXPECT_THROW({
		contact = Contact("12345123456", "Name", "Last", "0000000000", "Address");
	}, std::invalid_argument);
}

TEST_F(ContactTest, testContactIdNull) {
	EXPECT_THROW({
		contact = Contact("", "Name", "Last", "0000000000", "Address");
	}, std::invalid_argument);
}

TEST_F(ContactTest, testContactFirstNameLength) {
	EXPECT_THROW({
		contact.setFirstName("NameIsTooLong");
	}, std::invalid_argument);
}

TEST_F(ContactTest, testContactFirstNameNull) {
	EXPECT_THROW({
		contact.setFirstName("");
	}, std::invalid_argument);
}

TEST_F(ContactTest, testContactLastNameLength) {
	EXPECT_THROW({
		contact.setLastName("LastIsTooLong");
	}, std::invalid_argument);
}

TEST_F(ContactTest, testContactLastNameNull) {
	EXPECT_THROW({
		contact.setLastName("");
	}, std::invalid_argument);
}

TEST_P(ContactParamTest, testInvalidPhoneNumbers) {
	std::string testValue = GetParam();
	EXPECT_THROW({
		Contact("1", "John", "Doe", testValue, "123 Main St");
		}, std::invalid_argument);
}

INSTANTIATE_TEST_CASE_P(
	InvalidPhones,
	ContactParamTest,
	::testing::Values("123456789", "12345678901", "0NotDigits", "")
);

TEST_F(ContactTest, testContactAddressLength) {
	EXPECT_THROW({
		contact.setAddress("AddressIsWayTooLongSeriouslyBro");
	}, std::invalid_argument);
}

TEST_F(ContactTest, testContactAddressNull) {
	EXPECT_THROW({
		contact.setAddress("");
	}, std::invalid_argument);
}