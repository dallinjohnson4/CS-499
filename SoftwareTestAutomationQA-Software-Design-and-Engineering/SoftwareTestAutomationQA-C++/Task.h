#pragma once
#include <chrono>
#include <string>
#include <ctime>
#include <cctype>
#include <stdexcept>

//This file provides the definitions for the Task Class
class Task
{
	private: 
		std::string taskId;
		std::string name;
		std::string description;

		void verifyName(std::string name);
		void verifyDescription(std::string description);

	public:
		Task(std::string taskId, std::string name, std::string description);
		std::string getTaskId();
		std::string getName();
		void setName(std::string name);
		std::string getDescription();
		void setDescription(std::string description);
		void verifyTaskId(std::string taskId);
};

