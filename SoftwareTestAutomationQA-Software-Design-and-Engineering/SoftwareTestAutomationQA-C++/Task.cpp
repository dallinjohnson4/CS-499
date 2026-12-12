#include "pch.h"
#include "Task.h"

/*This class provides the layout for a Task object. It ensures that each Task
* has a unique ID, and that no fields are left blank. */
Task::Task(std::string taskId, std::string name, std::string description)
{
	verifyTaskId(taskId);

	verifyName(name);

	verifyDescription(description);

	this->taskId = taskId;
	this->name = name;
	this->description = description;
}

std::string Task::getTaskId() {
	return taskId;
}

std::string Task::getName() {
	return name;
}

void Task::setName(std::string name) {
	verifyName(name);

	this->name = name;
}

std::string Task::getDescription() {
	return description;
}

void Task::setDescription(std::string description) {
	verifyDescription(description);

	this->description = description;
}

void Task::verifyTaskId(std::string taskId) {
	if (taskId.empty() || taskId.length() > 10) {
		throw std::invalid_argument("Invalid ID");
	}
}

void Task::verifyName(std::string name) {
	if (name.empty() || name.length() > 20) {
		throw std::invalid_argument("Invalid name");
	}
}

void Task::verifyDescription(std::string description) {
	if (description.empty() || description.length() > 50) {
		throw std::invalid_argument("Invalid description");
	}
}