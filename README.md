# Engineering Route

Engineering Route is a QR code-based quiz application designed to provide users with an interactive, engaging, and educational experience across a campus environment. The project is developed following object-oriented programming principles and consists of a Java-based backend and an HTML-based user interface.

---

## Project Purpose

The purpose of this project is to offer a QR code-driven quiz system that encourages users to actively explore the campus while testing their knowledge in an enjoyable learning environment. When the first QR code is scanned, the system collects the username, starts the timer, and displays the first question.

---

## Project Architecture

The project is developed using a layered architecture approach:

* **Controller Layer**: Handles incoming user requests.
* **Service Layer**: Manages business logic.
* **Model Layer**: Contains classes representing quiz and result data.
* **Repository Layer**: (If applicable) Abstracts data access operations.

This architecture ensures modularity, maintainability, and ease of future development.

---

## Object-Oriented Programming Principles

* **Encapsulation**: Class fields are defined as private and accessed through getter and setter methods.
* **Abstraction**: Business logic is abstracted using service (and repository) layers.
* **Inheritance**: Repository interfaces extend predefined frameworks to reuse common functionality.
* **Polymorphism**: Interface-based design provides flexibility and improves testability.

---

## User Interface

The application features a simple and user-friendly interface:

* **Entry Screen**: The first QR code allows the user to enter a username and start the quiz.
* **Quiz Screen**: Displays the question content, multiple-choice options, remaining time, and progress.
* **Feedback**: Immediate feedback is provided for correct and incorrect answers.

---

## System Workflow (Summary)

1. The user scans a QR code.
2. The username is collected.
3. The timer is initialized and the question is displayed.
4. The user submits an answer.
5. Feedback is shown.
6. The process continues with the next QR code.
7. The quiz ends and the result is calculated.

---

## Technologies Used

* **Backend**: Java
* **Frontend**: HTML, CSS
* **Architecture**: Layered Architecture, OOP
* **Tools**: diagrams.net (UML & Flowchart)
