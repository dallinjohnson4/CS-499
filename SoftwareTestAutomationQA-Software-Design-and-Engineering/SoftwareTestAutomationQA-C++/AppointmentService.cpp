#include "pch.h"
#include "AppointmentService.h"
#include <chrono>
#include <string>
#include <ctime>
#include <unordered_map>
#include "Appointment.h"

/*This class provides the layout for an AppointmentService object. It ensures that the unordered map of Appointments
* cannot be duplicates of each other, and it handles the addition and removal of Appointment objects. */
AppointmentService::AppointmentService() {

}

void AppointmentService::addNewAppointment(std::string Id, std::tm appointmentDate, std::string description) {
	if (mapOfAppointments.find(Id) != mapOfAppointments.end()) {
		throw std::invalid_argument("This ID is not unique");
	}

	Appointment appointmentToAdd = Appointment(Id, appointmentDate, description);
	mapOfAppointments.emplace(appointmentToAdd.getAppointmentId(), appointmentToAdd);
}

void AppointmentService::deleteAppointment(std::string Id) {
	mapOfAppointments.erase(Id);
}