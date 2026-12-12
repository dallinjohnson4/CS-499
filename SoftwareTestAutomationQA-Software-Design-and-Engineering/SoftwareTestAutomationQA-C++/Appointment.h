#pragma once
#include <chrono>
#include <string>
#include <ctime>

//This file provides the definitions for the Appointment Class
class Appointment
{
	private: 
		std::string appointmentId;
		std::tm appointmentDate;
		std::string description;

		void verifyAppointmentId(std::string appointmentId);
		void verifyAppointmentDate(std::tm appointmentDate);
		void verifyDescription(std::string description);
	public:
		Appointment(std::string appointmentId, std::tm appointmentDate, std::string description);
		
		std::string getAppointmentId();
		void setAppointmentDate(std::tm appointmentDate);
		std::tm getAppointmentDate();
		void setDescription(std::string description);
		std::string getDescription();
		
};

