#include "pch.h"
#include "TaskService.h"

/*This class provides the layout for an TaskService object. It ensures that the unordered map of Tasks
* cannot be duplicates of each other, and it handles the addition and removal of Task objects. Additionally,
* it handles the updating of Task objects. */
void TaskService::addNewTask(std::string Id, std::string name, std::string description) {
	if (mapOfTasks.find(Id) != mapOfTasks.end()) {
		throw std::invalid_argument("This ID is not unique");
	}

	Task taskToAdd = Task(Id, name, description);
	mapOfTasks.emplace(taskToAdd.getTaskId(), taskToAdd);
}

void TaskService::deleteTask(std::string Id) {
	mapOfTasks.erase(Id);
}

void TaskService::updateName(std::string Id, std::string data) {
	auto it = mapOfTasks.find(Id);

	if (it == mapOfTasks.end()) {
		throw std::invalid_argument("This ID is not in use");
	}

	it->second.setName(data);
}

void TaskService::updateDescription(std::string Id, std::string data) {
	auto it = mapOfTasks.find(Id);

	if (it == mapOfTasks.end()) {
		throw std::invalid_argument("This ID is not in use");
	}

	it->second.setDescription(data);
}