#pragma once
#include "pch.h"
#include "Appointment.h"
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

    std::tm addDays(std::tm date, int days) {
        date.tm_mday += days;
        std::mktime(&date);
        return date;
    }
}

/* This class tests every method of the Appointment class and ensures that they are working as expected.
* It checks that variables cannot be left empty or filled with incorrect data. It watches for expected values and exceptions. */
class AppointmentTest : public ::testing::Test {
protected:
    std::tm today = getToday();
    std::tm tomorrow = addDays(today, 1);
    Appointment appointment{ "1234567890", tomorrow, "Valid description" };
};

TEST_F(AppointmentTest, testAppointmentCreation) {
    EXPECT_EQ(appointment.getAppointmentId(), "1234567890");
    EXPECT_EQ(appointment.getDescription(), "Valid description");

    std::tm savedDate = appointment.getAppointmentDate();
    EXPECT_EQ(savedDate.tm_year, tomorrow.tm_year);
    EXPECT_EQ(savedDate.tm_mon, tomorrow.tm_mon);
    EXPECT_EQ(savedDate.tm_mday, tomorrow.tm_mday);
}

TEST_F(AppointmentTest, testAppointmentIdLength) {
    EXPECT_THROW({
        Appointment invalidAppt("12345123456", tomorrow, "Valid description");
        }, std::invalid_argument);
}

TEST_F(AppointmentTest, testAppointmentIdNull) {
    EXPECT_THROW({
        Appointment invalidAppt("", tomorrow, "Description");
        }, std::invalid_argument);
}

TEST_F(AppointmentTest, testAppointmentDateInvalid) {
    std::tm yesterday = addDays(today, -1);
    EXPECT_THROW({
        Appointment pastAppt("12345", yesterday, "Valid description");
        }, std::invalid_argument);

    EXPECT_THROW({
        Appointment invalidAppt("1234512345", today, "Description");
        }, std::invalid_argument);
}

TEST_F(AppointmentTest, testAppointmentDateNull) {
    std::tm emptyDate{};
    EXPECT_THROW({
        Appointment invalidAppt("1234512345", emptyDate, "Description");
        }, std::invalid_argument);
}

TEST_F(AppointmentTest, testAppointmentDescriptionLength) {
    EXPECT_THROW({
        Appointment invalidAppt("1234512345", tomorrow, "ThisDescriptionIsTooLongAndThatIsHardToDoBecauseItMustBeLongerThan50CharactersAndThatIsALotOfCharactersToTypeForThisTest");
        }, std::invalid_argument);
}

TEST_F(AppointmentTest, testAppointmentDescriptionNull) {
    EXPECT_THROW({
        Appointment invalidAppt("1234512345", tomorrow, "");
        }, std::invalid_argument);
}