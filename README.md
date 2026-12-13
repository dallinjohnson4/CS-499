## Professional Self-Assessment

### Program Growth, Employability, and Core Computer Science Competencies

Completing my Computer Science coursework and assembling this ePortfolio in CS-499 has shaped how I think about software engineering. I look past surface-level functions to evaluate the architecture, data access bottlenecks, testability, and long-term maintainability. Revisiting my earlier work through this capstone taught me to question initial assumptions, such as recognizing when basic key lookups or prototypes need deeper structural or algorithmic rethinking, and to document why specific engineering trade-offs make sense. For prospective employers, this mindset means I can step into a codebase, diagnose performance or design limitations, implement verified improvements, and explain my decisions clearly.

Across my coursework and non-artifact program experiences, my growth spans five foundational areas:

**Collaborating in a team environment:** Working through collaborative coursework and team-oriented engineering assignments helped me coordinate shared goals, structure code clearly for others to read, and integrate feedback into iterative deliverables.

**Communicating with stakeholders:** Writing technical reflections, design rationales, and project documentation trained me to explain engineering choices and trade-offs clearly to both technical collaborators and non-technical stakeholders.


**Data structures and algorithms:** Studying complexity and algorithmic design in my coursework gave me the analytical foundation needed to identify query bottlenecks, choose appropriate structures, and handle edge cases reliably.


**Software engineering and database:** Coursework in software engineering and data systems taught me to structure maintainable modules, separate concerns cleanly, and design reliable persistence layers across application components.


**Security:** Coursework focused on software security and defensive programming reinforced validating inputs, protecting data integrity, and reducing vulnerabilities as part of sound system design rather than as an afterthought.



### How the ePortfolio Artifacts Fit Together

The enhancements that follow this self-assessment demonstrate my progression across **software design and engineering**, **algorithms and data structures**, and **databases and client-server architecture**:

[**Software Design & Engineering Enhancement:**](SoftwareTestAutomationQA-Software-Design-and-Engineering/) Translates a February 2026 Java CRM simulation (covering customer, appointment, and task records) into C++ with `.h` and `.cpp` separation, added code comments, and C++ unit tests, demonstrating cross-language fluency, test-driven quality assurance, and practical trade-offs between Java and C++.


[**Algorithms & Data Structures Enhancement:**](SoftwareTestAutomationQA-Algorithms-and-Data-Structures/) Refactors a February 2026 CS-320 Contact, Appointment, and Task manager by extracting shared logic into a `BaseService` helper class, adding tests, keeping an $O(1)$ `HashMap` alongside a `NavigableMap` red-black tree to improve chronological date-range queries from $O(n)$ full-collection scans to $O(\log n + k)$ (where $n$ is unique dates and $k$ is matching appointments), and adding a custom `NameTrie` prefix tree to improve prefix lookups from $O(n \cdot k)$ to $O(L + k)$ (where $L$ is prefix length and $k$ is matching contacts) while safely handling contacts with identical first and last names.


[**Databases Enhancement:**](Mobile-Architect_Programming-Databases) Evolves an April 2026 CS-360 Java/Android Studio weight-tracking application (featuring goal weight planning, daily logs, SMS goal notifications, and local SQLite storage) by engineering a decoupled Node.js and Express.js backend exposing CRUD endpoints tested in Postman and resolving build-caching and database-migration hurdles to establish a true client-server architecture.



Together, these three enhancements show how I audit existing code, apply algorithmic and architectural improvements with measurable impact, verify behavior through testing, and reflect candidly on engineering trade-offs.
