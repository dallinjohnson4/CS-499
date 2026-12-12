#pragma once
#include "pch.h"
#include "Task.h"
#include "TaskService.h"
#include <ctime>
#include <stdexcept>
#include <gtest/gtest.h>

/* This class tests every method of the TaskService class and ensures that they are working as expected.
* It checks that variables cannot be left empty or filled with incorrect data. It watches for expected values and exceptions. */
class TaskServiceTest : public ::testing::Test {
protected:
	TaskService testObject = TaskService();

	void SetUp() override {
		testObject.addNewTask("12345", "Name", "Description");
	}
};

TEST_F(TaskServiceTest, testAddNewTask) {
	EXPECT_EQ(testObject.mapOfTasks.at("12345").getTaskId(), "12345");
	EXPECT_EQ(testObject.mapOfTasks.at("12345").getName(), "Name");
	EXPECT_EQ(testObject.mapOfTasks.at("12345").getDescription(), "Description");
}

TEST_F(TaskServiceTest, testAddNewTaskInvalid) {
	EXPECT_THROW({
		testObject.addNewTask("12345", "Name", "Description");
	}, std::invalid_argument);
}

TEST_F(TaskServiceTest, testUpdateTaskName) {
	testObject.updateName("12345", "John");

	EXPECT_EQ(testObject.mapOfTasks.at("12345").getName(), "John");
}

TEST_F(TaskServiceTest, testUpdateTaskNameInvalid) {
	EXPECT_THROW({
		testObject.updateName("1234512345", "John");
	}, std::invalid_argument);
}

TEST_F(TaskServiceTest, testUpdateTaskDescription) {
	testObject.updateDescription("12345", "NewDescription");

	EXPECT_EQ(testObject.mapOfTasks.at("12345").getDescription(), "NewDescription");
}

TEST_F(TaskServiceTest, testUpdateTaskDescriptionInvalid) {
	EXPECT_THROW({
		testObject.updateDescription("1234512345", "Invalid");
	}, std::invalid_argument);
}

TEST_F(TaskServiceTest, testRemoveTaskInvalid) {
	testObject.deleteTask("WrongID");

	EXPECT_EQ(testObject.mapOfTasks.at("12345").getTaskId(), "12345");
}

TEST_F(TaskServiceTest, testRemoveTask) {
	testObject.deleteTask("12345");

	EXPECT_THROW({ 
		testObject.mapOfTasks.at("12345");
	}, std::out_of_range);
}