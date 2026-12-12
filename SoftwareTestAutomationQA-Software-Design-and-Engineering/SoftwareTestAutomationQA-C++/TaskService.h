#pragma once
#include "Task.h"
#include <unordered_map>
#include <chrono>
#include <string>
#include <ctime>
#include <cctype>
#include <stdexcept>

//This file provides the definitions for the TaskService Class
class TaskService
{
	public: 
		std::unordered_map <std::string, Task> mapOfTasks = std::unordered_map <std::string, Task>();
		void addNewTask(std::string Id, std::string name, std::string description);
		void deleteTask(std::string Id);
		void updateName(std::string Id, std::string data);
		void updateDescription(std::string Id, std::string data);
};

