#include "pch.h"
#include "ContactService.h"
#include "Contact.h"
#include <chrono>
#include <string>
#include <ctime>
#include <cctype>
#include <stdexcept>

/*This class provides the layout for an ContactService object. It ensures that the unordered map of Contacts
* cannot be duplicates of each other, and it handles the addition and removal of Contact objects. Additionally,
* it handles the updating of Contact records within the map. */

std::unordered_map <std::string, Contact> mapOfContacts = std::unordered_map <std::string, Contact>();

void ContactService::addNewContact(std::string Id, std::string firstName, std::string lastName, std::string phone, std::string address) {
	if (mapOfContacts.find(Id) != mapOfContacts.end()) {
		throw std::invalid_argument("This ID is not unique");
	}

	Contact contactToAdd = Contact(Id, firstName, lastName, phone, address);
	mapOfContacts.emplace(contactToAdd.getContactID(), contactToAdd);
}

void ContactService::deleteContact(std::string Id) {
	mapOfContacts.erase(Id);
}

void ContactService::updateLastName(std::string Id, std::string data) {
	auto it = mapOfContacts.find(Id);

	if (it == mapOfContacts.end()) {
		throw std::invalid_argument("This ID is not in use");
	}

	it->second.setLastName(data);
}

void ContactService::updatePhone(std::string Id, std::string data) {
	auto it = mapOfContacts.find(Id);

	if (it == mapOfContacts.end()) {
		throw std::invalid_argument("This ID is not in use");
	}

	it->second.setPhone(data);
}

void ContactService::updateAddress(std::string Id, std::string data) {
	auto it = mapOfContacts.find(Id);

	if (it == mapOfContacts.end()) {
		throw std::invalid_argument("This ID is not in use");
	}

	it->second.setAddress(data);
}

void ContactService::updateFirstName(std::string Id, std::string data) {
	auto it = mapOfContacts.find(Id);

	if (it == mapOfContacts.end()) {
		throw std::invalid_argument("This ID is not in use");
	}

	it->second.setFirstName(data);
}