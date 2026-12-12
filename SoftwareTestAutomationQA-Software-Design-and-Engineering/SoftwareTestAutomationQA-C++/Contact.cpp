#include "pch.h"
#include "Contact.h"
#include <chrono>
#include <string>
#include <ctime>
#include <cctype>
#include <stdexcept>

/*This class provides the layout for a Contact object. It ensures that each Contact
* has a unique ID, and that phone numbers only consist of digits. */
Contact::Contact(std::string contactID, std::string firstName, std::string lastName, std::string phone, std::string address) {
	verifyContactId(contactID);

	verifyFirstName(firstName);

	verifyLastName(lastName);

	verifyPhone(phone);

	verifyAddress(address);

	this->contactID = contactID;
	this->firstName = firstName;
	this->lastName = lastName;
	this->phone = phone;
	this->address = address;
}

std::string Contact::getContactID() {
	return this->contactID;
}

void Contact::setFirstName(std::string firstName) {
	verifyFirstName(firstName);

	this->firstName = firstName;
}

std::string Contact::getFirstName() {
	return this->firstName;
}

void Contact::setLastName(std::string lastName) {
	verifyLastName(lastName);

	this->lastName = lastName;
}

std::string Contact::getLastName() {
	return this->lastName;
}

void Contact::setPhone(std::string phone) {
	verifyPhone(phone);

	this->phone = phone;
}

std::string Contact::getPhone() {
	return this->phone;
}

void Contact::setAddress(std::string address) {
	verifyAddress(address);

	this->address = address;
}

std::string Contact::getAddress() {
	return this->address;
}

void Contact::verifyContactId(std::string contactId) {
	if (contactId.empty() || contactId.length() > 10) {
		throw std::invalid_argument("Invalid ID");
	}
}

void Contact::verifyFirstName(std::string firstName) {
	if (firstName.empty() || firstName.length() > 10) {
		throw std::invalid_argument("Invalid first name");
	}
}

void Contact::verifyLastName(std::string lastName) {
	if (lastName.empty() || lastName.length() > 10) {
		throw std::invalid_argument("Invalid last name");
	}
}

void Contact::verifyPhone(std::string phone) {
	if (phone.empty() || phone.length() > 10 || phone.length() < 10) {
		throw std::invalid_argument("Invalid phone number");
	}
	else {
		for (size_t i = 0; i < phone.length(); i++) {
			if (!std::isdigit(static_cast<unsigned char>(phone[i]))) {
				throw std::invalid_argument("Phone number contains a character that is not a digit");
			}
		}
	}
}

void Contact::verifyAddress(std::string address) {
	if (address.empty() || address.length() > 30) {
		throw std::invalid_argument("Invalid address");
	}
}