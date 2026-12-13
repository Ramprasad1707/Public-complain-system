# Public Complaint Registration and Resolution System

A console-based Java micro-project for the course **Object Oriented Concepts with Java (1BCS302)**, Department of AI & ML, Bangalore Institute of Technology.

Citizens can register civic complaints (water, electricity, roads, sanitation, street lights, public safety) and track them. An administrator can view, search and update complaint status with remarks. Records are saved to a file using Java object serialization.

## Features

- Citizen menu: register a complaint, track by Complaint ID, view complaints by mobile number
- Admin menu (login required): view all, search by ID, update status (Registered / In Progress / Resolved) with remarks
- Unique Complaint IDs starting at 1001, continuing after restarts
- Input validation (empty fields, non-numeric input, 10-digit mobile number)
- Persistent storage in `complaints.dat`

## OOP concepts used

| Concept | Where |
|---|---|
| Abstraction | abstract class `User` |
| Inheritance | `Citizen` and `Admin` extend `User` |
| Polymorphism | overridden `displayRole()` |
| Encapsulation | private fields with getters in `User` and `Complaint` |
| Collections | `ArrayList<Complaint>` in `ComplaintManager` |
| File handling / Exceptions | `ObjectOutputStream` / `ObjectInputStream`, try-with-resources |

## Project structure

```
Main.java              Entry point, menus, admin login, input helpers
User.java              Abstract base class
Citizen.java           Citizen role
Admin.java             Administrator role
Complaint.java         Complaint entity
ComplaintManager.java  Business logic and file persistence
docs/                  Micro-project report (.docx)
```

## Requirements

- JDK 8 or later

## How to run

```
javac *.java
java Main
```

Demo admin login: username `admin`, password `admin123`
(hard-coded for demonstration only, not suitable for production).

## Team

| Name | USN |
|---|---|
| Rajeshwari | 1BI25AI114 |
| Rakesh Gowda K C | 1BI25AI115 |
| Rakshita Patil | 1BI25AI116 |
| Ramprasad | 1BI25AI117 |

**Guide:** Prof. Yamini Sahukar P., Assistant Professor, Dept. of AI&ML, BIT, Bengaluru-04
