Team ID: 56
Project Title: Traffic Violation Tracker System

Team Members:
Athulya Krishnakumar (2025BCY0007)
Shivananda Chandra (2025BCS0039)

Problem Description:
The Traffic Violation Tracker System is a console-based application designed to help authorities manage and record road traffic offenses. 
It allows users to register violations like speeding and signal jumping against specific driver licenses.
 The system automatically calculates fines based on the severity of the offense and provides summaries of total fines collected. 
 It aims to streamline record-keeping and promote road safety through an organized digital interface.


Java Concepts Used:
Classes & Objects: Used to model real-world entities like Person, Violation, and TrafficService.
Encapsulation: Implemented using private fields and public getter/setter methods in the Person and Violation classes.
Inheritance: The Violation class serves as a parent class for specific types like SpeedingViolation and SignalJumpViolation.
Interface: The FineCalculator interface defines the contract for fine calculation logic implemented by the service.
Arrays: An array of Violation objects is used to store and manage up to 100 violation records.
Strings: Used for license plate tracking, name storage, and case-insensitive comparisons using .equalsIgnoreCase().
Exception Handling: Implemented using try-catch blocks to handle NumberFormatException and IllegalArgumentException for robust user input validation.
Packages: The code is organized into packages (app, models, violations, service) to maintain a clean directory structure.


How to Compile:
Open the terminal/command prompt at the root folder.
Run the following command:
javac app/Main.java

How to Run:
While in the root folder, run the following command:
java app/Main

Contribution of Each Member:
Athulya Krishnakumar: Developed the Model classes (Person, Violation), implemented the Inheritance logic, and handled the String processing for license numbers.
Shivananda C: Developed the TrafficService logic, implemented the Interface, handled Exception management, and designed the main menu-driven interface.