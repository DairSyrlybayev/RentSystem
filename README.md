# Rental Agency Management System

## Project Description

This project is a simple Java application that represents a car rental agency. It allows the agency to store and manage cars using arrays and object-oriented programming principles.

The program demonstrates classes, objects, constructors, encapsulation, validation, methods and exception handling.

## Classes

### 1. Car
Represents a car available in the rental agency.

Main features:
- Unique ID generation using a static field.
- Different car properties, such as brand, model, year, price and fuel type.
- Getters and setters with input validation.
- Car rental and return operations.
- Rental price calculation.
- Custom `toString()` method.

### 2. Agency
Manages a collection of cars using an array.

Main features:
- Add a car.
- Find a car by ID.
- Remove a car by ID.
- Display all cars.
- Calculate the average rental price.
- Count cars by status.
- Display cars by status.

### 3. Main
Demonstrates the main functionality of the application without requiring user input.

### 4. CarTest
Contains automated checks for normal, boundary and invalid cases. Each test prints PASS or FAIL.

## Technologies

- Java
- Object-Oriented Programming
- Arrays
- Enums
- Exception Handling

## How to Run

Make sure Java JDK is installed.

Compile the project:

```bash
javac Car.java Agency.java Main.java CarTest.java
```

Run the main program:

```bash
java Main
```

Run the tests:

```bash
java CarTest
```

## Testing

The `CarTest` class contains 19 checks covering:

- Normal operations.
- Boundary values.
- Invalid input and exceptions.
- Agency operations.
- Car rental and return functionality.
