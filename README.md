# To-Do List Manager

A simple desktop application built in Java using Swing that allows users to manage their daily tasks.
Built as a semester project for SCD Lab to demonstrate core software development concepts.

---

## 📋 Project Description

The To-Do List Manager lets users:
- Add new tasks
- Mark tasks as completed
- Delete tasks
- See instant feedback and error messages for invalid actions

---

## 💡 Concepts Demonstrated

### 1. Event Handling
Button click listeners are used for all three main actions:
- "Add Task" button reads input and adds to the list
- "Mark Done" button updates the selected task's status
- "Delete" button removes the selected task

### 2. Exception Handling
All user actions are wrapped in try/catch blocks:
- Empty task input throws an error message
- Clicking Mark Done or Delete with nothing selected shows an error
- Invalid list index access is caught and reported gracefully

### 3. Code Refactoring
- Project is split into `todo.model` and `todo.ui` packages
- `TodoItem` handles a single task, `TodoManager` handles the list
- Helper methods like `refreshList()`, `showError()`, and `setStatus()` avoid code duplication
- Meaningful class and method names throughout

### 4. Unit Testing
6 automated JUnit 5 test cases written in `TodoManagerTest.java`:
- Adding a valid task
- Adding an empty task (expects exception)
- Marking a task as done
- Marking with invalid index (expects exception)
- Deleting a task
- Deleting with invalid index (expects exception)

### 5. Git & GitHub
- Project maintained using Git with meaningful commit messages
- Full development history available in the repository

---

## 🖥️ Screenshots

### Main Application Window

<img width="451" height="403" alt="Screenshot 2026-05-31 at 7 04 09 PM" src="https://github.com/user-attachments/assets/6240e09b-1799-4159-8981-5754de81cbc3" />


### Adding a Task

<img width="451" height="403" alt="Screenshot 2026-05-31 at 7 04 29 PM" src="https://github.com/user-attachments/assets/997e9390-8ac7-4013-9a77-7929441d9962" />

### Task Marked as Done

<img width="451" height="403" alt="Screenshot 2026-05-31 at 7 04 29 PM" src="https://github.com/user-attachments/assets/bd14ea21-c3c8-4b65-93c1-f17130105397" />

### Error Message

<img width="451" height="403" alt="Screenshot 2026-05-31 at 7 04 54 PM" src="https://github.com/user-attachments/assets/a439fb45-dab2-4038-aef6-e7a7d7a89ab3" />

<img width="451" height="403" alt="Screenshot 2026-05-31 at 7 05 10 PM" src="https://github.com/user-attachments/assets/15385f1c-6b5c-4e47-8a71-9d2828456487" />

<img width="451" height="403" alt="Screenshot 2026-05-31 at 7 04 48 PM" src="https://github.com/user-attachments/assets/5b274a76-6963-4dd0-a020-d73869d3e0ee" />

### Unit Test

<img width="421" height="489" alt="Screenshot 2026-05-31 at 7 13 16 PM" src="https://github.com/user-attachments/assets/4dd270e5-5c42-4ac6-8cb2-53df38396a27" />

---

## ⚙️ Setup Instructions

### Requirements
- Java JDK 11 or higher
- Eclipse IDE for Java Developers
- JUnit 5 (added via Eclipse Build Path)

### Steps to Run
1. Clone this repository:
