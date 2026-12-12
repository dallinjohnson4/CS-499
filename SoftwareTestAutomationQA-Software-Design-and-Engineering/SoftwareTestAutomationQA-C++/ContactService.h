#pragma once
#include "Contact.h"
#include <chrono>
#include <string>
#include <ctime>
#include <cctype>
#include <stdexcept>
#include <unordered_map>

//This file provides the definitions for the ContactService Class
class ContactService
{
	public:
		std::unordered_map <std::string, Contact> mapOfContacts = std::unordered_map <std::string, Contact>();
		void addNewContact(std::string Id, std::string firstName, std::string lastName, std::string phone, std::string address);
		void deleteContact(std::string Id);
		void updateLastName(std::string Id, std::string data);
		void updatePhone(std::string Id, std::string data);
		void updateAddress(std::string Id, std::string data);
		void updateFirstName(std::string Id, std::string data);
};

