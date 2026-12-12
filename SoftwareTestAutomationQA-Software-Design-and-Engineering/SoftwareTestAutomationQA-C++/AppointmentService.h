#pragma once
#include <chrono>
#include <string>
#include <ctime>
#include <unordered_map>
#include "Appointment.h"

//This file provides the definitions for the AppointmentService Class
class AppointmentService {
public:
	std::unordered_map <std::string, Appointment> mapOfAppointments;

	AppointmentService();
	void addNewAppointment(std::string Id, std::tm appointmentDate, std::string description);
	void deleteAppointment(std::string Id);
};