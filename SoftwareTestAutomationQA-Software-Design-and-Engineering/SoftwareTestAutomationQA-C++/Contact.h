#pragma once
#include <chrono>
#include <string>
#include <ctime>

//This file provides the definitions for the Contact Class
class Contact
{
	private:
		std::string contactID;
		std::string firstName;
		std::string lastName;
		std::string phone;
		std::string address;

		void verifyContactId(std::string contactId);
		void verifyFirstName(std::string firstName);
		void verifyLastName(std::string lastName);
		void verifyPhone(std::string phone);
		void verifyAddress(std::string address);

	public:
		Contact(std::string contactID, std::string firstName, std::string lastName, std::string phone, std::string address);
		std::string getContactID();
		void setFirstName(std::string firstName);
		std::string getFirstName();
		void setLastName(std::string lastName);
		std::string getLastName();
		void setPhone(std::string phone);
		std::string getPhone();
		void setAddress(std::string address);
		std::string getAddress();
};

