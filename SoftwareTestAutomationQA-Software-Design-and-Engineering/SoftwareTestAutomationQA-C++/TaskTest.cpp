#pragma once
#include "pch.h"
#include "Task.h"
#include <ctime>
#include <stdexcept>
#include <gtest/gtest.h>

/* This class tests every method of the Task class and ensures that they are working as expected.
* It checks that variables cannot be left empty or filled with incorrect data. It watches for expected values and exceptions. */
class TaskTest : public ::testing::Test {
protected:
	Task task = Task("1234512345", "Name", "Description");
};

TEST_F(TaskTest, testTask) {
	EXPECT_EQ(task.getTaskId(), "1234512345");
	EXPECT_EQ(task.getName(), "Name");
	EXPECT_EQ(task.getDescription(), "Description");
}

TEST_F(TaskTest, testTaskIdLength) {
	EXPECT_THROW({
		task = Task("12345123456", "Name", "Description");
		}, std::invalid_argument);
}

TEST_F(TaskTest, testTaskIdNull) {
	EXPECT_THROW({
		task = Task("", "Name", "Description");
		}, std::invalid_argument);
}

TEST_F(TaskTest, testTaskNameLength) {
	EXPECT_THROW({
		task = Task("1234512345", "NameIsFarTooLongItShouldNotBeThisLong", "Description");
		}, std::invalid_argument);
}

TEST_F(TaskTest, testTaskNameNull) {
	EXPECT_THROW({
		task = Task("1234512345", "", "Description");
		}, std::invalid_argument);
}

TEST_F(TaskTest, testTaskDescriptionLength) {
	EXPECT_THROW({
		task = Task("1234512345", "Name", "TaskDescriptionIsFarTooLongItShouldNotBeThisLongItKeepsGoingOnAndOnUntilItIsMuchMoreThan50Characters");
		}, std::invalid_argument);
}

TEST_F(TaskTest, testTaskDescriptionNull) {
	EXPECT_THROW({
		task = Task("1234512345", "Name", "");
		}, std::invalid_argument);
}