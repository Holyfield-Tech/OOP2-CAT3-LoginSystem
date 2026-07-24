# OOP2 CAT 3 - Java Login System

This repository contains a simple, Swing-based Java Applet login interface implemented as part of the Object Oriented Programming 2 coursework.

## Description

The system provides a basic graphical user interface with inputs for a username and a password. It verifies the entered credentials against preset values and displays either a success message or an error message based on the input.

### Features
* **Swing GUI Components:** Implements `JApplet`, `JLabel`, `JTextField`, `JPasswordField`, and `JButton`.
* **Validation Logic:** Performs check on the input values to determine authentication success.
* **Reset Functionality:** Clears user input fields instantly.
* **Visual Dialog Feedback:** Displays modal pop-ups (`JOptionPane`) for user notification.

## Credentials for Testing

To test the login functionality, use the following preset credentials:

| Field | Value |
| :--- | :--- |
| **Username** | `WAINAINA` |
| **Password** | `password123` |

## How to Run the Project

Since this is a Java Applet, it requires a Java Development Kit (JDK) environment to compile and execute.

### 1. Compile the Code
Open your terminal/command prompt, navigate to the project directory, and compile the file:
```bash
javac LoginApplet.java
