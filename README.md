# Dallin Johnson | CS-499 Computer Science Capstone ePortfolio

Welcome to my CS-499 Computer Science Capstone ePortfolio. This page organizes my professional self-assessment, code review video, and before-and-after artifact enhancements across software design and engineering, algorithms and data structures, and databases.

## Quick Navigation
* [Professional Self-Assessment](#professional-self-assessment)
* [Code Review Video](#code-review-video)
* [Artifact Enhancements (Before and After)](#artifact-enhancements-before-and-after)
  * [1. Software Design and Engineering](#1-software-design-and-engineering)
  * [2. Algorithms and Data Structures](#2-algorithms-and-data-structures)
  * [3. Databases](#3-databases)

---

## Professional Self-Assessment

### Program Growth, Employability, and Core Computer Science Competencies

Completing my Computer Science coursework and assembling this ePortfolio in CS-499 has shaped how I think about software engineering. I look past surface-level functions to evaluate the architecture, data access bottlenecks, testability, and long-term maintainability. Revisiting my earlier work through this capstone taught me to question initial assumptions, such as recognizing when basic key lookups or prototypes need deeper structural or algorithmic rethinking, and to document why specific engineering trade-offs make sense. For prospective employers, this mindset means I can step into a codebase, diagnose performance or design limitations, implement verified improvements, and explain my decisions clearly.

Across my coursework and non-artifact program experiences, my growth spans five foundational areas:

**Collaborating in a team environment:** Working through collaborative coursework and team-oriented engineering assignments helped me coordinate shared goals, structure code clearly for others to read, and integrate feedback into iterative deliverables. I focused on making code and expected behaviors clear and verifiable for teammates, reviewers, and end users. Rather than leaving assumptions implicit across classes or layers, I structured shared service and validation logic alongside clean interfaces and repeatable unit tests so anyone reading or extending the codebase can understand how components interact. Explicit Callbacks In the mobile application, WeightAdapter decouples row-level delete actions from the hosting activity or view layer through a dedicated callback interface and a bounds check, while MainActivity2 communicates system feedback and state changes back to the user via Toast messages, AlertDialog prompts, and server refreshes:
```
public interface OnDeleteClickListener {
    void onDeleteClick(int logId, int position);
}
```

**Communicating with stakeholders:** Writing technical reflections, design rationales, and project documentation trained me to explain engineering choices and trade-offs clearly to both technical collaborators and non-technical stakeholders. This was simulated in every course by presenting us with stakeholder conversations that we would then need to interpret and fulfill accordingly. The Mobile application app was one of these courses, as they presented us with the needs of an individual, and asked us to fulfill those needs as we interpreted them. The layout below was built specifically for an individual that was looking to track their weight. This gave me experience speaking with users that are not as familiar with programming.
```
-------------------------------------
|             textView              |  <- Goal display (top)
|                                   |
|            goalWeight             |  <- Set Goal Weight button
|                                   |
|  [editTextText]        [button]   |  <- Weight input + Weigh-in button
|  -------------------------------  |
|  |                             |  |
|  |       dynamic (GridView)    |  |  <- Weight log list (bottom)
|  |                             |  |
|  -------------------------------  |
+-----------------------------------+
```

**Data structures and algorithms:** Studying complexity and algorithmic design in my coursework gave me the analytical foundation needed to identify query bottlenecks, choose appropriate structures, and handle edge cases reliably.


**Software engineering and database:** Coursework in software engineering and data systems taught me to structure maintainable modules, separate concerns cleanly, and design reliable persistence layers across application components.


**Security:** Coursework focused on software security and defensive programming reinforced validating inputs, protecting data integrity, and reducing vulnerabilities as part of sound system design rather than as an afterthought. I centralized input checks so domain models and setters enforce consistent rules in one place rather than duplicating validation logic:   
```
public static void verifyPhone(String phone) {
    if (phone == null || !PHONE_PATTERN.matcher(phone).matches()) {
        throw new IllegalArgumentException("Phone number must be exactly 10 digits");
    }
}
```


---

## Code Review Video

My recorded code review walks through the existing code in `SoftwareTestAutomationQA` and `Mobile-Architect_Programming` and explains my planned enhancements across Software Design and Engineering, Algorithms and Data Structures, and Databases.

* [**Code Review Link**](https://youtu.be/9zn62vC-LhU)

---

## Artifact Enhancements (Before and After)

### 1. Software Design and Engineering
Translates a February 2026 Java CRM simulation (covering customer, appointment, and task records) into C++ with `.h` and `.cpp` separation, added code comments, and C++ unit tests to demonstrate cross-language fluency, test-driven quality assurance, and practical trade-offs between Java and C++.

**Project Reflection:** [View](https://github.com/dallinjohnson4/CS-499/blob/main/SoftwareTestAutomationQA-Software-Design-and-Engineering/Reflection_SoftwareDesign%26Engineering.MD)

* **Before (Original Java Code):** [SoftwareTestAutomationQA-Before](https://github.com/dallinjohnson4/CS-499/tree/main/SoftwareTestAutomationQA-Before)
* **After (C++ Enhancement):** [SoftwareTestAutomationQA-Software-Design-and-Engineering](https://github.com/dallinjohnson4/CS-499/tree/main/SoftwareTestAutomationQA-Software-Design-and-Engineering)

### 2. Algorithms and Data Structures
Refactors a February 2026 CS-320 Contact, Appointment, and Task manager by extracting shared logic into a `BaseService` helper class, expanding unit tests, keeping an O(1) `HashMap` alongside a `NavigableMap` red-black tree to improve chronological date-range queries from O(n) full-collection scans to O(log n + k) (where n is unique dates and k is matching appointments), and adding a custom `NameTrie` prefix tree to improve prefix lookups from O(n * k) to O(L + k) (where L is prefix length and k is matching contacts) while guarding shared name paths when contacts share identical first and last names.

**Project Reflection:** [View](https://github.com/dallinjohnson4/CS-499/blob/main/SoftwareTestAutomationQA-Algorithms-and-Data-Structure/Reflection_Algorithms%26DataStructure.MD)

* **Before (Original Service and Lookup Code):** [SoftwareTestAutomationQA-Before](https://github.com/dallinjohnson4/CS-499/tree/main/SoftwareTestAutomationQA-Before)
* **After (Algorithms and Data Structures Enhancement):** [SoftwareTestAutomationQA-Algorithms-and-Data-Structure](https://github.com/dallinjohnson4/CS-499/tree/main/SoftwareTestAutomationQA-Algorithms-and-Data-Structure)

### 3. Databases
Evolves an April 2026 CS-360 Java/Android Studio weight-tracking application (featuring goal weight planning, daily logs, SMS goal notifications, and local SQLite storage) by engineering a decoupled Node.js and Express.js backend exposing CRUD endpoints verified in Postman and resolving build-caching and database-migration hurdles to establish a true client-server architecture.

**Project Reflection:** [View](https://github.com/dallinjohnson4/CS-499/blob/main/Mobile-Architect_Programming-Databases/Reflection_Databases.MD)

* **Before (Local SQLite Android App):** [Mobile-Architect_Programming-Before](https://github.com/dallinjohnson4/CS-499/tree/main/Mobile-Architect_Programming-Before)
* **After (Client-Server and Backend Enhancement):** [Mobile-Architect_Programming-Databases](https://github.com/dallinjohnson4/CS-499/tree/main/Mobile-Architect_Programming-Databases)
