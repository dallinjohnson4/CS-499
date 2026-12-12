#include "pch.h"
#include "Appointment.h"
#include <chrono>
#include <string>
#include <ctime>

/*This class provides the layout for an Appointment object. It ensures that each Appointment
* has a unique ID, and that Appointments cannot be set for today or for previous dates.
*/
Appointment::Appointment(std::string appointmentId, std::tm appointmentDate, std::string description) {
	verifyAppointmentId(appointmentId);

	verifyAppointmentDate(appointmentDate);

	verifyDescription(description);

	this->appointmentId = appointmentId;
	this->appointmentDate = appointmentDate;
	this->description = description;
}

std::string Appointment::getAppointmentId() {
	return this->appointmentId;
}

void Appointment::setAppointmentDate(std::tm appointmentDate) {
	verifyAppointmentDate(appointmentDate);

	this->appointmentDate = appointmentDate;
}

std::tm Appointment::getAppointmentDate() {
	return this->appointmentDate;
}

void Appointment::setDescription(std::string description) {
	verifyDescription(description);

	this->description = description;
}

std::string  Appointment::getDescription() {
	return this->description;
}

void Appointment::verifyAppointmentId(std::string appointmentId) {
	if (appointmentId.empty() || appointmentId.length() > 10) {
		throw std::invalid_argument("Invalid ID");
	}
}

void Appointment::verifyAppointmentDate(std::tm appointmentDate) {
	std::time_t now = std::time(nullptr);
	std::tm today{};
	localtime_s(&today, &now);

	// Zero out time fields so we compare calendar dates only (like Java's LocalDate)
	today.tm_hour = 0;
	today.tm_min = 0;
	today.tm_sec = 0;
	today.tm_isdst = -1;

	appointmentDate.tm_hour = 0;
	appointmentDate.tm_min = 0;
	appointmentDate.tm_sec = 0;
	appointmentDate.tm_isdst = -1;

	std::time_t todayTime = std::mktime(&today);
	std::time_t apptTime = std::mktime(&appointmentDate);

	if (apptTime == -1 || apptTime <= todayTime) {
		throw std::invalid_argument("Invalid date");
	}
}

void Appointment::verifyDescription(std::string description) {
	if (description.empty() || description.length() > 50) {
		throw std::invalid_argument("Invalid description");
	}
}

