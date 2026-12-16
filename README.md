# Assignment 1 - Petri Lab

## 1. Project Description

This Java project simulates microbes in a Petri dish.
Microbes can eat, lose energy, divide and die.
The PetriDish class stores microbes in an array and manages them.
I also added tests to check if the methods work correctly.

## 2. How to Compile and Run

Java 17 or newer is required.

Compile:

```bash
javac -d out src/*.java
```

Run the program:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out PetriTests
```

## 3. Screenshots

### Simulation Start

![Simulation Start](docs/screenshots/mainstart.png)

### Final Result

![Final Result](docs/screenshots/main.png)

### Test Results

![Test Results](docs/screenshots/tests.png)

All 12 tests passed, with 0 failed tests.

### UML Class Diagram

![Class Diagram](docs/classes.png)

## 4. Design Decisions

### Why are there no setters for species, energy and generation?

Species cannot change after the microbe is created.
Energy is controlled by the eat(), live() and divide() methods.
Generation is set when a microbe is created.
During division, the daughter gets a generation number
that is one higher than the parent's.

### Why does tick() save before?

Saving the before value prevents daughter microbes from
participating in the same tick.
Even though they do not have enough energy to divide,
this keeps the simulation correct.

### Bug and Fix

In the eat() method, I used energy -= food instead of
energy += food.
Because of this, the microbe lost energy instead of gaining it.
I fixed this by changing -= to +=.

## 5. AI Usage

I used ChatGPT to understand the assignment requirements, get explanations and code examples, find mistakes, and check my English. AI assistance also included implementation examples for the Java classes and help with the UML diagram and formatting of this README.