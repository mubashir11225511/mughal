HOSPITAL MANAGEMENT SYSTEM - STUDENT LEVEL VERSION

How to run:
1. Extract the ZIP file.
2. Open the HospitalManagementSystem_Student folder in VS Code.
3. Open Terminal > New Terminal.
4. Run: javac *.java
5. Run: java Main

This version uses simple Java classes, ArrayList, Swing buttons, JOptionPane,
try/catch and file handling.

Included:
- Add, view, search and delete patients
- Add and view doctors
- Book and view appointments
- Data is saved in .dat files in the project folder

OOP concepts:
- Classes and objects: Patient, Doctor, Appointment, HospitalSystem
- Encapsulation: private fields in Person and Appointment
- Inheritance: Patient and Doctor extend Person
- Polymorphism: Patient and Doctor override showInfo()
- Abstraction: abstract Person class
- Interface: Manageable
- Exception handling: try/catch for invalid age and other input errors

Student note:
This is a simple learning version. It does not yet include update records,
appointment deletion, billing, or a polished dashboard. Add these features
after understanding the current code, and confirm requirements with your teacher.
