#pragma once
#include "pch.h"
#include "AppointmentService.h"
#include <ctime>
#include <stdexcept>

namespace {
    std::tm getToday() {
        std::time_t now = std::time(nullptr);
        std::tm today{};
        localtime_s(&today, &now);
        today.tm_hour = 0;
        today.tm_min = 0;
        today.tm_sec = 0;
        today.tm_isdst = -1;
        return today;
    }

    // Helper function to add days to a std::tm date
    std::tm addDays(std::tm date, int days) {
        date.tm_mday += days;
        std::mktime(&date); // Normalizes month/year rollovers automatically
        return date;
    }
}

/* This class tests every method of the AppointmentService class and ensures that they are working as expected.
* It checks that variables cannot be left empty or filled with incorrect data. It watches for expected values and exceptions. */
class AppointmentServiceTest : public ::testing::Test {
protected:
    std::tm today = getToday();
    std::tm tomorrow = addDays(today, 1);
    AppointmentService testObject = AppointmentService();

    void SetUp() override {
        testObject.addNewAppointment("12345", tomorrow, "Description");
    }
};

TEST_F(AppointmentServiceTest, testAddNewTask) {
    EXPECT_EQ(testObject.mapOfAppointments.at("12345").getAppointmentId(), "12345");
    EXPECT_EQ(testObject.mapOfAppointments.at("12345").getDescription(), "Description");

    std::tm savedDate = testObject.mapOfAppointments.at("12345").getAppointmentDate();
    EXPECT_EQ(savedDate.tm_year, tomorrow.tm_year);
    EXPECT_EQ(savedDate.tm_mon, tomorrow.tm_mon);
    EXPECT_EQ(savedDate.tm_mday, tomorrow.tm_mday);
}

TEST_F(AppointmentServiceTest, testAddNewAppointmentInvalid) {
    EXPECT_THROW({
        testObject.addNewAppointment("12345", tomorrow, "Description");
	}, std::invalid_argument);
}

TEST_F(AppointmentServiceTest, testRemoveInvalid) {
	testObject.deleteAppointment("WrongID");

    EXPECT_EQ(testObject.mapOfAppointments.at("12345").getAppointmentId(), "12345");
}

TEST_F(AppointmentServiceTest, testRemoveAppointment) {
	testObject.deleteAppointment("12345");

    EXPECT_THROW({
	    testObject.mapOfAppointments.at("12345");
    }, std::out_of_range);
}