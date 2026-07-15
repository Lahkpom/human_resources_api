# Overview

## Capstone Case Study

### Creating an API for a Human Resources Program
- This presentation outlines a practice, not a mid-lesson exercise
- Unlike an exercise, this practice is a lab, which offers a slightly larger challenge, uses open-ended instructions, and is meant to be completed at the end of the course
        - Open-ended instructions more accurately reflect the reality of software engineering
        - You are told the specifications and features that your code must implement
        - But it's up to you, the developer, to determine the best solution. You'll thik critically about your solution
        - Because of this critical-thinking component, you should come away with a better understanding of Java concepts and what aspects of the language may be beneficial to study more deeply
        - The minimum amount of knowledge you need has been discussed in class
        - The Java language provides a robust application programming interface (API). These are the language's classes, fields and methods that facilite interactions you need to write software
        - In this lab, you'll write your own APIs that will allow others to develop human resource applications

    Case Study Challenge: Classes & Functionality
        - Create classes to model an Employee and Department
        - The associated classes must utilize constructors, and their fields must be fully encapsulated
        - Employee data tracks an individual's ID, name and salary
        - It should also be possible to print this data on individual employes
        - A Department knows about each of its employees
        - Expect each Department to have a unique name, which can also be retrieved and printed
        - You'll need to write additional methods to allow processing of department data
        - Test your API within the main method of an additional class    
*/

// ////////////////////////////////////////////////////////////////////////////
// 13.2. Methodology
// ////////////////////////////////////////////////////////////////////////////
/*
    Suggested Methodology
        - Read through the description until you feel you have a good understanding of what is being asked
        - Begin to design the Department and Employee classes. What fields and methods will they have?
        - Create the project in NetBeans and the HRApp class with the main method. Test that it compiles and runs and prints the initial message
        - Create the Employee class and add fields and methods you feel confident about
        - Test creating and printing instances of Employees from the main method
        - Create the Department class. You should do this iteratively and incrementally, adding new methods as you need them, code it and test it
        - Start with the methods you feel most confortable with and get those working first. Then turn to the more difficult methods. Use the recorded solution only as a last resort if you get stuck
        - All the code needed to solve this case study is already presented in one form or another in the course materials. Feel free to research on the web to get help if you need it

    Employee Class
        - Each Employee has an int identification number, a String name, and a double salary
        - Encapsulate all fields, and provide getter and setter methods for each
        - Initialize these fields with a constructor
        - override the toString() method to print these fields

    Department Class
        - Create additional fields as needed, as you write methods to process Department data. All fields must be private. Your progam must no crash as a result of calling these methods
            - Create a private Employee array field to store all Employees in a Department. The Department should have a capacity of 10 Employees
            - Provide a method to add an Employee to the Department. Ensure the number of Employees does not exceed the Department's capacity
            - Provide a method to return an array of all Employees in the Department. This array must not contain null values
            - Provide a method to return the number of Employees currently in the Department
            - Provide a method to identify an Employee based on their identification number. Return the Employee object if it exists
            - Provide a method that returns the total salary of all Employees in the Department
            - Provide a method that returns the average salary of Employees in the Department

    HRApp Class
        - This class contains a single main method. This is where you'll test the API you¡ve written. This includes testing for scenarios where code may be vulnerable to crashing
        - Create a print statement to say the application is starting 
        - Create a new Department
        - Call toString() to print information about the Department
        - Create a few Employees and add them to the Department
        - Locate an employee by their identification number. Call toString() to print the information about this Employee 
        - Get every Employee in the Department and print their information
        - Print the total salary of the Department
        - Print the average salary of the Department

    Program Output Example
        HR App Starts
        Department: Department Education
        Employee: 101 Ann 123
        Employee: 102 Bob 123
        Employee: 102 Ray 123
        Total Salary: 369
        Average Salary: 123
*/
