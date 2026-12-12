#pragma once
#include "pch.h"
#include "Contact.h"
#include "ContactService.h"
#include <ctime>
#include <stdexcept>
#include <gtest/gtest.h>

/* This class tests every method of the ContactService class and ensures that they are working as expected.
* It checks that variables cannot be left empty or filled with incorrect data. It watches for expected values and exceptions. */
class ContactServiceTest : public ::testing::Test {
protected:
	ContactService testObject = ContactService();

	void SetUp() override {
		testObject.addNewContact("12345", "Name", "Last", "0000000000", "Address");
	}
};


TEST_F(ContactServiceTest, testAddNewContact) {
	EXPECT_EQ(testObject.mapOfContacts.at("12345").getContactID(), "12345");
	EXPECT_EQ(testObject.mapOfContacts.at("12345").getFirstName(), "Name");
	EXPECT_EQ(testObject.mapOfContacts.at("12345").getLastName(), "Last");
	EXPECT_EQ(testObject.mapOfContacts.at("12345").getPhone(), "0000000000");
	EXPECT_EQ(testObject.mapOfContacts.at("12345").getAddress(), "Address");
}

TEST_F(ContactServiceTest, testAddNewContactInvalid) {
	EXPECT_THROW({
		testObject.addNewContact("12345", "Name", "Last", "0000000000", "Address");
	}, std::invalid_argument);
}

TEST_F(ContactServiceTest, testUpdateFirstName) {
	testObject.updateFirstName("12345", "John");

	EXPECT_EQ(testObject.mapOfContacts.at("12345").getFirstName(), "John");
}

TEST_F(ContactServiceTest, testUpdateFirstNameInvalid) {
	EXPECT_THROW({
		testObject.updateFirstName("1234512345", "John");
	}, std::invalid_argument);
}

TEST_F(ContactServiceTest, testUpdateLastName) {
	testObject.updateLastName("12345", "Doe");

	EXPECT_EQ(testObject.mapOfContacts.at("12345").getLastName(), "Doe");
}

TEST_F(ContactServiceTest, testUpdateLastNameInvalid) {
	EXPECT_THROW({
		testObject.updateLastName("1234512345", "Doe");
	}, std::invalid_argument);
}

TEST_F(ContactServiceTest, testUpdatePhone) {
	testObject.updatePhone("12345", "1234567890");

	EXPECT_EQ(testObject.mapOfContacts.at("12345").getPhone(), "1234567890");
}

TEST_F(ContactServiceTest, testUpdatePhoneInvalid) {
	EXPECT_THROW({
		testObject.updatePhone("1234512345", "1234567890");
	}, std::invalid_argument);
}

TEST_F(ContactServiceTest, testUpdateAddress) {
	testObject.updateAddress("12345", "First Drive");

	EXPECT_EQ(testObject.mapOfContacts.at("12345").getAddress(), "First Drive");
}

TEST_F(ContactServiceTest, testUpdateAddressInvalid) {
	EXPECT_THROW({
		testObject.updateAddress("1234512345", "First Drive");
	}, std::invalid_argument);
}

TEST_F(ContactServiceTest, testRemoveInvalid) {
	testObject.deleteContact("WrongID");

	EXPECT_EQ(testObject.mapOfContacts.at("12345").getContactID(), "12345");
}

TEST_F(ContactServiceTest, testRemoveContact) {
	testObject.deleteContact("12345");

	EXPECT_THROW({ 
		testObject.mapOfContacts.at("12345");
	}, std::out_of_range);
}